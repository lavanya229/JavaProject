package Array;

public class GreatestArr {
    public static int findGreatest(int[] arr) {
        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array is empty or null");
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 5, 3, 9, 2};
        System.out.println("Greatest element: " + findGreatest(numbers));
    }
}