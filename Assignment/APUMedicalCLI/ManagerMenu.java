public class ManagerMenu extends Menu {
    public ManagerMenu(Clinic clinic, Console in, User me) {
        super(clinic, in, me);
        addUserActions("Manager");
        addUserActions("Staff");
        addUserActions("Doctor");
        add("View all appointments, feedbacks and comments", () -> show(a -> true));
        add("Generate analysed report", () -> System.out.println(clinic.report()));
    }
}
