package lab7;

import java.util.Scanner;

public class RpnCalculator {

    private static final String ERROR = "ERROR";

    public static String evaluate(String expression) {
        if (expression == null) {
            return ERROR;
        }
        String trimmed = expression.trim();
        if (trimmed.isEmpty()) {
            return ERROR;
        }

        String[] tokens = trimmed.split("\\s+");
        long[] stack = new long[tokens.length];
        int size = 0;

        for (String token : tokens) {
            if (isOperator(token)) {
                if (size < 2) {
                    return ERROR;
                }
                size--;
                long right = stack[size];
                size--;
                long left = stack[size];

                if (token.equals("/") && right == 0) {
                    return ERROR;
                }

                stack[size] = calculate(token, left, right);
                size++;
            } else {
                try {
                    stack[size] = Long.parseLong(token);
                } catch (NumberFormatException e) {
                    return ERROR;
                }
                size++;
            }
        }

        if (size != 1) {
            return ERROR;
        }
        return String.valueOf(stack[0]);
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static long calculate(String operator, long left, long right) {
        if (operator.equals("+")) {
            return left + right;
        }
        if (operator.equals("-")) {
            return left - right;
        }
        if (operator.equals("*")) {
            return left * right;
        }
        return left / right;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String line = "";
        if (scanner.hasNextLine()) {
            line = scanner.nextLine();
        }
        System.out.println(evaluate(line));
    }
}
