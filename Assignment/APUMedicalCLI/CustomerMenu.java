public class CustomerMenu extends Menu {
    public CustomerMenu(Clinic clinic, Console in, User me) {
        super(clinic, in, me);
        add("View my appointments and history", () -> show(a -> a.customerId().equals(me.id())));
        add("Comment on doctor and staff", () -> {
            Appointment a = pickAppointment(x -> x.customerId().equals(me.id())
                    && (x.status() == Appointment.Status.COMPLETED || x.status() == Appointment.Status.PAID));
            clinic.comment(a.id(), in.ask("Comment on doctor"), in.ask("Comment on staff"));
            System.out.println("Thank you.");
        });
    }
}
