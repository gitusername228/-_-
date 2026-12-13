package lab7;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

public class DequeCli {

    private static final String ERROR = "ERROR";

    private final RingDeque deque;

    public DequeCli() {
        this(RingDeque.DEFAULT_CAPACITY);
    }

    public DequeCli(int capacity) {
        deque = new RingDeque(capacity);
    }

    public void run(Scanner in, PrintStream out) {
        while (in.hasNextLine()) {
            String line = in.nextLine();
            if (line.trim().equalsIgnoreCase("EXIT")) {
                break;
            }
            String result = handle(line);
            if (result != null) {
                out.println(result);
            }
        }
    }

    public String handle(String line) {
        String[] parts = line.trim().split("\\s+");
        String command = parts[0].toUpperCase(Locale.ROOT);
        int argsCount = parts.length - 1;

        try {
            switch (command) {
                case "ADD_FIRST":
                    if (argsCount != 1) {
                        return ERROR;
                    }
                    deque.addFirst(parts[1]);
                    return null;
                case "ADD_LAST":
                    if (argsCount != 1) {
                        return ERROR;
                    }
                    deque.addLast(parts[1]);
                    return null;
                case "REMOVE_FIRST":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    return deque.removeFirst();
                case "REMOVE_LAST":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    return deque.removeLast();
                case "FIRST":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    return deque.first();
                case "LAST":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    return deque.last();
                case "SIZE":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    return String.valueOf(deque.size());
                case "EMPTY":
                    if (argsCount != 0) {
                        return ERROR;
                    }
                    if (deque.isEmpty()) {
                        return "YES";
                    }
                    return "NO";
                default:
                    return ERROR;
            }
        } catch (IllegalStateException e) {
            return ERROR;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        new DequeCli().run(scanner, System.out);
    }
}
