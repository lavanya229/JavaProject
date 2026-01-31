package Flowcontrol;

import java.util.Scanner;

public class PrintEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int EvenSum=0;
        int OddSum=0;
        for(int i=0;i<=n;i++){
        if (i % 2 == 0) {
            EvenSum=EvenSum+i;
            
        } else {
             OddSum=OddSum+i;
        }
    }
    System.out.println("Sum of Even numbers:"+EvenSum);
    System.out.println("Sum of Odd numbers:"+OddSum);

    }
}