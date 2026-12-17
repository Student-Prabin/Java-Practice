import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public abstract class Menu {
    protected final Clinic clinic;
    protected final Console in;
    protected final User me;
    private final Map<String, Runnable> actions = new LinkedHashMap<>();

    protected Menu(Clinic clinic, Console in, User me) {
        this.clinic = clinic;
        this.in = in;
        this.me = me;
        add("Edit my profile", () -> editUser(me, me.role()));
    }

    protected void add(String label, Runnable action) { actions.put(label, action); }

    /** Runs until the user chooses to log out. */
    public void run() {
        List<String> labels = new ArrayList<>(actions.keySet());
        while (true) {
            System.out.println("\n=== " + me.role() + " menu: " + me.name() + " ===");
            for (int i = 0; i < labels.size(); i++) System.out.println("  " + (i + 1) + ". " + labels.get(i));
            System.out.println("  0. Logout");
            int n = in.number(labels.size());
            if (n == 0) return;
            try { actions.get(labels.get(n - 1)).run(); }
            catch (IllegalArgumentException e) { System.out.println("! " + e.getMessage()); }
        }
    }

    protected void editUser(User u, String role) {
        boolean isNew = u == null;
        String name = isNew ? in.ask("Name") : in.ask("Name", u.name());
        String email = isNew ? in.ask("Email") : in.ask("Email", u.email());
        String password = isNew ? in.ask("Password") : in.ask("Password (Enter keeps current)");
        if (!isNew && password.isEmpty()) password = u.password();
        String phone = isNew ? in.ask("Phone") : in.ask("Phone", u.phone());
        String extra = "";
        if (role.equals("Doctor")) extra = isNew ? in.ask("Specialty") : in.ask("Specialty", u.extra());
        clinic.saveUser(u, role, name, email, password, phone, extra);
        System.out.println("Saved.");
    }

    /** Create, read, update and delete for one role. */
    protected void addUserActions(String role) {
        add("Add " + role, () -> editUser(null, role));
        add("View " + role + " list", () -> {
            List<User> list = clinic.usersByRole(role);
            if (list.isEmpty()) System.out.println("No records.");
            list.forEach(u -> System.out.println(u + " | " + u.email() + " | " + u.phone()));
        });
        add("Update " + role, () -> editUser(pickUser(role), role));
        add("Delete " + role, () -> {
            User u = pickUser(role);
            if (in.ask("Delete " + u.name() + "? (y/n)").equalsIgnoreCase("y")) {
                clinic.deleteUser(me, u.id());
                System.out.println("Deleted.");
            }
        });
    }

    protected User pickUser(String role) {
        return in.choose("Select " + role, clinic.usersByRole(role), User::toString);
    }

    private List<Appointment> find(Predicate<Appointment> filter) {
        return clinic.appointments().stream().filter(filter).collect(Collectors.toList());
    }

    private String summary(Appointment a) {
        return a.id() + " | " + a.time() + " | Customer: " + clinic.nameOf(a.customerId())
                + " | Doctor: " + clinic.nameOf(a.doctorId()) + " | " + a.status();
    }

    protected Appointment pickAppointment(Predicate<Appointment> filter) {
        return in.choose("Select appointment", find(filter), this::summary);
    }

    protected void show(Predicate<Appointment> filter) {
        List<Appointment> list = find(filter);
        if (list.isEmpty()) System.out.println("No appointments.");
        for (Appointment a : list) {
            System.out.println("\n" + summary(a));
            if (!a.charge().isEmpty()) System.out.println("  Charge: RM " + a.charge() + " " + a.method());
            if (!a.feedback().isEmpty()) System.out.println("  Doctor feedback: " + a.feedback());
            if (!a.doctorComment().isEmpty()) System.out.println("  Comment on doctor: " + a.doctorComment());
            if (!a.staffComment().isEmpty()) System.out.println("  Comment on staff: " + a.staffComment());
        }
    }
}
