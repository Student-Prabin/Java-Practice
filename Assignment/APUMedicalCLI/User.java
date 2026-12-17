public abstract class User implements Entity {
    private final String id;
    private String name, email, password, phone;

    protected User(String id) { this.id = id; }

    public static User create(String role, String id) {
        switch (role) {
            case "Manager": return new Manager(id);
            case "Staff": return new Staff(id);
            case "Doctor": return new Doctor(id);
            case "Customer": return new Customer(id);
            default: throw new IllegalArgumentException("Unknown role: " + role);
        }
    }

    public static User parse(String[] f) {
        User u = create(f[1], f[0]);
        u.update(f[2], f[3], f[4], f[5], f[6]);
        return u;
    }

    public void update(String name, String email, String password, String phone, String extra) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    public abstract String role();
    public abstract Menu createMenu(Clinic clinic, Console console);
    public String extra() { return ""; }

    public String id() { return id; }
    public String name() { return name; }
    public String email() { return email; }
    public String phone() { return phone; }
    public String password() { return password; }
    public boolean passwordMatches(String p) { return password.equals(p); }

    public String[] fields() { return new String[]{id, role(), name, email, password, phone, extra()}; }
    @Override public String toString() { return id + " - " + name + (extra().isEmpty() ? "" : " (" + extra() + ")"); }
}
