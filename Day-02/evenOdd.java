import java.util.Scanner;
public class evenOdd{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Number: ");
        int num = sc.nextInt();

        if(num < 0){
            System.out.println("You enter negative number.");
        
        }else if(num % 2 == 0){
            System.out.println("Your number "+ num + " is Even");
        
        }else{
            System.out.println("Your number "+ num + " is Odd");
        }

        System.out.println("What is he difference = or ==?: ");
        System.out.println("== is used to compare values; = is used to assign a value.");
        
        sc.close();
    }
}
