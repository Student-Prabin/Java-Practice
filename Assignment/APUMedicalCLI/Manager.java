public class Manager extends User {
    public Manager(String id) { super(id); }
    @Override public String role() { return "Manager"; }
    @Override public Menu createMenu(Clinic c, Console in) { return new ManagerMenu(c, in, this); }
}
