public class Appointment implements Entity {
    public enum Status { BOOKED, ASSIGNED, COMPLETED, PAID }

    private final String id, customerId, time;
    private String doctorId = "", staffId, charge = "", method = "", feedback = "", doctorComment = "", staffComment = "";
    private Status status = Status.BOOKED;

    public Appointment(String id, String customerId, String staffId, String time) {
        this.id = id; this.customerId = customerId; this.staffId = staffId; this.time = time;
    }

    public static Appointment parse(String[] f) {
        Appointment a = new Appointment(f[0], f[1], f[3], f[4]);
        a.doctorId = f[2]; a.status = Status.valueOf(f[5]); a.charge = f[6]; a.method = f[7];
        a.feedback = f[8]; a.doctorComment = f[9]; a.staffComment = f[10];
        return a;
    }

    private void require(boolean ok, String message) {
        if (!ok) throw new IllegalArgumentException(message);
    }

    public void assign(String doctor) {
        require(status == Status.BOOKED || status == Status.ASSIGNED, "A completed appointment cannot be reassigned.");
        doctorId = doctor; status = Status.ASSIGNED;
    }

    public void complete(String amount, String text) {
        require(status == Status.ASSIGNED, "Only an ASSIGNED appointment can be completed.");
        charge = amount; feedback = text; status = Status.COMPLETED;
    }

    public void pay(String staff, String paymentMethod) {
        require(status == Status.COMPLETED, "Payment needs a COMPLETED, unpaid appointment.");
        staffId = staff; method = paymentMethod; status = Status.PAID;
    }

    public void comment(String forDoctor, String forStaff) {
        require(status == Status.COMPLETED || status == Status.PAID, "You can comment after the consultation.");
        doctorComment = forDoctor; staffComment = forStaff;
    }

    public String id() { return id; }
    public String customerId() { return customerId; }
    public String doctorId() { return doctorId; }
    public String staffId() { return staffId; }
    public String time() { return time; }
    public Status status() { return status; }
    public String charge() { return charge; }
    public String method() { return method; }
    public String feedback() { return feedback; }
    public String doctorComment() { return doctorComment; }
    public String staffComment() { return staffComment; }

    public String[] fields() {
        return new String[]{id, customerId, doctorId, staffId, time, status.name(), charge, method,
                feedback, doctorComment, staffComment};
    }
}
