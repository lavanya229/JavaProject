package Flowcontrol.Iteration;
import java.util.Scanner;
public class nsum {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter a natural number:");
       int n = sc.nextInt();
       int sum=0;
        /*for (int i = 1; i <= n; i++) {
            sum += i;
        }*/
       sum=(n*(n+1))/2;
        System.out.println("sum of " + n + " natural numbers is: " + sum);
    }
}