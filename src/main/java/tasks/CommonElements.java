package tasks;

public class CommonElements {

    public static int countCommon(int[] first, int[] second) {
        int i = 0;
        int j = 0;
        int count = 0;

        while (i < first.length && j < second.length) {
            if (first[i] == second[j]) {
                count++;
                i++;
                j++;
            } else if (first[i] < second[j]) {
                i++;
            } else {
                j++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        int[] first = {4, 8, 12};
        int[] second = {2, 8, 12, 16};
        System.out.println(countCommon(first, second));
    }
}
