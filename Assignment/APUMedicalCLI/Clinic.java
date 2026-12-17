import java.io.*;
import java.math.BigDecimal;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.*;
import java.util.*;

/** Business rules; the GUI never edits the files directly. */
public class Clinic {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm").withResolverStyle(ResolverStyle.STRICT);
    private final DataStore<User> users = new DataStore<>("users.txt", User::parse);
    private final DataStore<Appointment> appointments = new DataStore<>("appointments.txt", Appointment::parse);

    public Clinic() {
        if (users.all().isEmpty())
            saveUser(null, "Manager", "Admin", "admin@apu.my", "admin123", "0123456789", "");
    }

    private static void check(boolean ok, String message) {
        if (!ok) throw new IllegalArgumentException(message);
    }

    private static String clean(String s) {
        s = s.trim();
        check(!s.isEmpty(), "All required fields must be filled in.");
        check(!s.contains("|") && !s.contains("\n"), "The | symbol and line breaks are not allowed.");
        return s;
    }

    public User login(String email, String password) {
        for (User u : users.all())
            if (u.email().equalsIgnoreCase(email.trim()) && u.passwordMatches(password)) return u;
        throw new IllegalArgumentException("Wrong email or password.");
    }

    public void saveUser(User existing, String role, String name, String email, String password,
                         String phone, String extra) {
        name = clean(name); email = clean(email); password = clean(password); phone = clean(phone);
        check(name.matches("[\\p{L} .'/-]{2,60}"), "Enter a valid name.");
        check(email.matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+"), "Enter a valid email address.");
        check(password.length() >= 6, "Password needs at least 6 characters.");
        check(phone.matches("\\d{8,15}"), "Phone must be 8 to 15 digits.");
        for (User u : users.all())
            check(u == existing || !u.email().equalsIgnoreCase(email), "That email is already registered.");
        if (role.equals("Doctor")) extra = clean(extra);
        User u = existing != null ? existing : User.create(role, users.nextId(role.substring(0, 1)));
        u.update(name, email, password, phone, extra);
        users.put(u);
    }

    public void deleteUser(User actor, String id) {
        check(!actor.id().equals(id), "You cannot delete your own account.");
        for (Appointment a : appointments.all())
            check(!List.of(a.customerId(), a.doctorId(), a.staffId()).contains(id),
                    "This user has appointment records and cannot be deleted.");
        users.remove(id);
    }

    public User user(String id) { return users.get(id); }

    public List<User> usersByRole(String role) {
        List<User> list = users.all();
        list.removeIf(u -> !u.role().equals(role));
        return list;
    }

    public String nameOf(String id) { return users.get(id) == null ? "-" : users.get(id).name(); }
    public List<Appointment> appointments() { return appointments.all(); }

    public Appointment appointment(String id) {
        Appointment a = appointments.get(id);
        check(a != null, "Select an appointment first.");
        return a;
    }

    public void book(String customerId, String staffId, String when) {
        LocalDateTime time;
        try { time = LocalDateTime.parse(when.trim(), FORMAT); }
        catch (DateTimeParseException e) { throw new IllegalArgumentException("Use yyyy-MM-dd HH:mm with a real date."); }
        check(time.isAfter(LocalDateTime.now()), "The appointment must be in the future.");
        String text = time.format(FORMAT);
        for (Appointment a : appointments.all())
            check(!a.customerId().equals(customerId) || !a.time().equals(text), "Customer already has that time slot.");
        appointments.put(new Appointment(appointments.nextId("A"), customerId, staffId, text));
    }

    public void assign(String id, String doctorId) {
        Appointment target = appointment(id);
        for (Appointment a : appointments.all())
            check(a == target || !a.doctorId().equals(doctorId) || !a.time().equals(target.time()),
                    "That doctor is already booked at this time.");
        target.assign(doctorId);
        appointments.save();
    }

    public void complete(String id, String charge, String feedback) {
        check(charge.trim().matches("\\d{1,6}(\\.\\d{1,2})?") && new BigDecimal(charge.trim()).signum() > 0,
                "Charge must be a positive amount, e.g. 80.50");
        appointment(id).complete(new BigDecimal(charge.trim()).setScale(2).toPlainString(), clean(feedback));
        appointments.save();
    }

    public String pay(String id, String staffId, String method) {
        Appointment a = appointment(id);
        a.pay(staffId, method);
        appointments.save();
        String receipt = "APU MEDICAL CENTRE - RECEIPT\nAppointment: " + id + "\nDate: " + a.time()
                + "\nCustomer: " + nameOf(a.customerId()) + "\nDoctor: " + nameOf(a.doctorId())
                + "\nAmount: RM " + a.charge() + "\nPaid by: " + method + "\nCollected by: " + nameOf(staffId);
        try { Files.writeString(Paths.get("receipt_" + id + ".txt"), receipt); }
        catch (IOException e) { throw new UncheckedIOException(e); }
        return receipt;
    }

    public void comment(String id, String forDoctor, String forStaff) {
        appointment(id).comment(clean(forDoctor), clean(forStaff));
        appointments.save();
    }

    public String report() {
        Map<Appointment.Status, Integer> statuses = new EnumMap<>(Appointment.Status.class);
        Map<String, Integer> visits = new TreeMap<>(), months = new TreeMap<>();
        Map<String, BigDecimal> revenue = new TreeMap<>();
        BigDecimal total = BigDecimal.ZERO;
        for (Appointment a : appointments.all()) {
            statuses.merge(a.status(), 1, Integer::sum);
            months.merge(a.time().substring(0, 7), 1, Integer::sum);
            if (!a.doctorId().isEmpty()) visits.merge(nameOf(a.doctorId()), 1, Integer::sum);
            if (a.status() == Appointment.Status.PAID) {
                BigDecimal amount = new BigDecimal(a.charge());
                total = total.add(amount);
                revenue.merge(nameOf(a.doctorId()), amount, BigDecimal::add);
            }
        }
        StringBuilder r = new StringBuilder("ANALYSED REPORT\n\nTotal appointments: " + appointments.all().size()
                + "\nTotal revenue collected: RM " + total + "\n\nBy status\n");
        statuses.forEach((k, v) -> r.append("  " + k + ": " + v + "\n"));
        r.append("\nAppointments per month\n");
        months.forEach((k, v) -> r.append("  " + k + "  " + "#".repeat(v) + " " + v + "\n"));
        r.append("\nPer doctor\n");
        visits.forEach((k, v) -> r.append("  " + k + ": " + v + " appointment(s), RM "
                + revenue.getOrDefault(k, BigDecimal.ZERO) + "\n"));
        return r.toString();
    }
}
