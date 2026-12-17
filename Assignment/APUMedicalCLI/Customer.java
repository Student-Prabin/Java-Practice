public class Customer extends User {
    public Customer(String id) { super(id); }
    @Override public String role() { return "Customer"; }
    @Override public Menu createMenu(Clinic c, Console in) { return new CustomerMenu(c, in, this); }
}
