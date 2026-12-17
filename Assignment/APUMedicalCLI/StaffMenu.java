import java.util.List;

public class StaffMenu extends Menu {
    public StaffMenu(Clinic clinic, Console in, User me) {
        super(clinic, in, me);
        addUserActions("Customer");
        add("Book appointment", () -> {
            User c = pickUser("Customer");
            clinic.book(c.id(), me.id(), in.ask("Date and time (yyyy-MM-dd HH:mm)"));
            System.out.println("Booked.");
        });
        add("Assign doctor", () -> {
            Appointment a = pickAppointment(x -> x.status() == Appointment.Status.BOOKED
                    || x.status() == Appointment.Status.ASSIGNED);
            clinic.assign(a.id(), pickUser("Doctor").id());
            System.out.println("Assigned.");
        });
        add("Collect payment", () -> {
            Appointment a = pickAppointment(x -> x.status() == Appointment.Status.COMPLETED);
            String method = in.choose("Payment method", List.of("Cash", "Card", "E-wallet"), m -> m);
            System.out.println("\n" + clinic.pay(a.id(), me.id(), method));
        });
        add("View all appointments", () -> show(a -> true));
    }
}
