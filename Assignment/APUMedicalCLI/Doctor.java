public class Doctor extends User {
    private String specialty = "";
    public Doctor(String id) { super(id); }
    @Override public void update(String n, String e, String pw, String ph, String extra) {
        super.update(n, e, pw, ph, extra);
        specialty = extra;
    }
    @Override public String extra() { return specialty; }
    @Override public String role() { return "Doctor"; }
    @Override public Menu createMenu(Clinic c, Console in) { return new DoctorMenu(c, in, this); }
}
