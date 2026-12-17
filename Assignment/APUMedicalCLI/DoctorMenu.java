public class DoctorMenu extends Menu {
    public DoctorMenu(Clinic clinic, Console in, User me) {
        super(clinic, in, me);
        add("View my appointments and history", () -> show(a -> a.doctorId().equals(me.id())));
        add("Enter charge and feedback", () -> {
            Appointment a = pickAppointment(x -> x.doctorId().equals(me.id())
                    && x.status() == Appointment.Status.ASSIGNED);
            clinic.complete(a.id(), in.ask("Charge (RM)"), in.ask("Feedback"));
            System.out.println("Saved.");
        });
    }
}
