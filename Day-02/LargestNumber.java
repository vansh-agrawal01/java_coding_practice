import java.util.Scanner;
public class LargestNumber{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your first number: ");
        int a = sc.nextInt();
        System.out.println("Enter your second number: ");
        int b= sc.nextInt();
        System.out.println("Enter your third number: ");
        int c = sc.nextInt();

        if(a >= b && a >= c){
            System.out.println("Your first number ("+a+") is largest.");
        }else if(b >= a && b >= c){
            System.out.println("Your second number ("+b+") is largest.");
        }else{
            System.out.println("Your third number ("+c+") is largest.");
        }
        sc.close();
    }
}
