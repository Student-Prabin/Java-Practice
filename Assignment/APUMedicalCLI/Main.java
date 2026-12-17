public class Main {
    public static void main(String[] args) {
        Clinic clinic = new Clinic();
        Console in = new Console();
        while (true) {
            System.out.println("\n=== APU Medical Centre ===\n  1. Login\n  2. Register as customer\n  0. Exit");
            int choice = in.number(2);
            if (choice == 0) return;
            try {
                if (choice == 1) {
                    clinic.login(in.ask("Email"), in.ask("Password")).createMenu(clinic, in).run();
                } else {
                    clinic.saveUser(null, "Customer", in.ask("Name"), in.ask("Email"),
                            in.ask("Password"), in.ask("Phone"), "");
                    System.out.println("Registered. You can now log in.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("! " + e.getMessage());
            }
        }
    }
}
