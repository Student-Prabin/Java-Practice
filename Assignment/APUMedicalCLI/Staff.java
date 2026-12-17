public class Staff extends User {
    public Staff(String id) { super(id); }
    @Override public String role() { return "Staff"; }
    @Override public Menu createMenu(Clinic c, Console in) { return new StaffMenu(c, in, this); }
}
