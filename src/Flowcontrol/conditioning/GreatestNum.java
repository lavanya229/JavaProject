package Flowcontrol.conditioning;
import java.util.Scanner;
public class GreatestNum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter First number");
        int a=sc.nextInt();
        System.out.println("Enter Second number");
        int b=sc.nextInt();
        System.out.println("Enter Third number");
        int c=sc.nextInt();
        /*if(a>b&&a>c)
        {
            System.out.println("First number is greatest:"+a);
        }
        else if(b>c)
        {
            System.out.println("Second number is greatest:"+b);
        }
        else
        {
            System.out.println("Third number is greatest:"+c);
        }*/
        System.out.println(Math.max(a,Math.max(b,c)));

    }
}