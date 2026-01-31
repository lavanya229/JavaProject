package Flowcontrol;
import java.util.Scanner;
public class Grade {
    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the first subject marks:");
        int s1=sc.nextInt();
        System.out.println("Enter the second subject marks:");
        int s2=sc.nextInt();

        System.out.println("Enter the third subject marks:");
        int s3=sc.nextInt();
             System.out.println("Enter the fourth subject marks:");
        int s4=sc.nextInt();
         System.out.println("Enter the fifth subject marks:");
        int s5=sc.nextInt();
        int total=s1+s2+s3+s4+s5;
        float percentage=(total/500.0f)*100;
        System.out.println("The percentage is:"+percentage);
        if(percentage>=90){
            System.out.println("Grade A");
        }
        else if(percentage>=80){
            System.out.println("Grade B");
        }
        else if(percentage>=70){
            System.out.println("Grade C");
        }
        else if(percentage>=60){
            System.out.println("Grade D");
        }
        else if(percentage>=40){
            System.out.println("Grade E");
        }
        else{
            System.out.println("Grade F");
        }
    }
}
