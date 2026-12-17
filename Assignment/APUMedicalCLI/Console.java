import java.util.*;
import java.util.function.Function;

/** All keyboard input goes through this class. */
public class Console {
    private final Scanner scanner = new Scanner(System.in);

    public String ask(String label) {
        System.out.print(label + ": ");
        if (!scanner.hasNextLine()) System.exit(0);
        return scanner.nextLine().trim();
    }

    /** Pressing Enter keeps the current value. */
    public String ask(String label, String current) {
        String value = ask(label + " [" + current + "]");
        return value.isEmpty() ? current : value;
    }

    public int number(int max) {
        while (true) {
            String s = ask("Choice");
            if (s.matches("\\d{1,4}") && Integer.parseInt(s) <= max) return Integer.parseInt(s);
            System.out.println("Enter a number from 0 to " + max + ".");
        }
    }

    public <T> T choose(String title, List<T> options, Function<T, String> label) {
        if (options.isEmpty()) throw new IllegalArgumentException("No records available.");
        System.out.println("\n" + title);
        for (int i = 0; i < options.size(); i++)
            System.out.println("  " + (i + 1) + ". " + label.apply(options.get(i)));
        System.out.println("  0. Cancel");
        int n = number(options.size());
        if (n == 0) throw new IllegalArgumentException("Cancelled.");
        return options.get(n - 1);
    }
}
