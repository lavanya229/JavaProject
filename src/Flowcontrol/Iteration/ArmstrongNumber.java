package Flowcontrol.Iteration;

public class ArmstrongNumber {
    public static int count(int n){
        int count = 0;
        while (n != 0) {
            n /= 10;
            count++;
        }
        return count;
    }
    public static void main(String[] args) {
        int num = 313; // You can change this number to test other cases
        int originalNum = num;
        int sum = 0;
        int digits = count(num);

        while (num != 0) {
            int digit = num % 10;
            sum += Math.pow(digit, digits);
            num /= 10;
        }

        if (sum == originalNum) {
            System.out.println(originalNum + " is an Armstrong number.");
        } else {
            System.out.println(originalNum + " is not an Armstrong number.");
        }
    }
}
