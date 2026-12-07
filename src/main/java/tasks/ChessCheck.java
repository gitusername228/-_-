package tasks;

public class ChessCheck {

    static void checkSquare(String square) {
        if (square == null || square.length() != 2) {
            throw new IllegalArgumentException("Неверная клетка: " + square);
        }
        char letter = square.charAt(0);
        char digit = square.charAt(1);
        if (letter < 'a' || letter > 'h' || digit < '1' || digit > '8') {
            throw new IllegalArgumentException("Неверная клетка: " + square);
        }
    }

    public static int column(String square) {
        checkSquare(square);
        return square.charAt(0) - 'a';
    }

    public static int row(String square) {
        checkSquare(square);
        return square.charAt(1) - '1';
    }

    public static String squareColor(String square) {
        int sum = column(square) + row(square);
        if (sum % 2 == 0) {
            return "тёмная";
        }
        return "светлая";
    }

    public static boolean canMove(String piece, String from, String to) {
        int columnDiff = Math.abs(column(from) - column(to));
        int rowDiff = Math.abs(row(from) - row(to));

        if (columnDiff == 0 && rowDiff == 0) {
            return false;
        }

        switch (piece) {
            case "ладья":
                return columnDiff == 0 || rowDiff == 0;
            case "слон":
                return columnDiff == rowDiff;
            case "ферзь":
                return columnDiff == 0 || rowDiff == 0 || columnDiff == rowDiff;
            case "конь":
                return columnDiff * rowDiff == 2;
            case "король":
                return columnDiff <= 1 && rowDiff <= 1;
            default:
                throw new IllegalArgumentException("Неизвестная фигура: " + piece);
        }
    }

    public static String check(String piece, String from, String to) {
        String answer;
        if (canMove(piece, from, to)) {
            answer = "ход допустим";
        } else {
            answer = "ход недопустим";
        }
        return from + ": " + squareColor(from) + ", " + to + ": " + squareColor(to) + ", " + answer;
    }

    public static void main(String[] args) {
        System.out.println(check("слон", "c1", "h6"));
    }
}
