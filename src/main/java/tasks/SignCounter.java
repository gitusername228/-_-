package tasks;

public class SignCounter {

    public static int[] countSigns(int[] numbers) {
        int positive = 0;
        int negative = 0;
        int zero = 0;

        for (int number : numbers) {
            if (number > 0) {
                positive++;
            } else if (number < 0) {
                negative++;
            } else {
                zero++;
            }
        }

        return new int[]{positive, negative, zero};
    }

    public static void main(String[] args) {
        int[] result = countSigns(new int[]{1, 2, -3, -4});
        System.out.println(result[0] + ", " + result[1] + ", " + result[2]);
    }
}
