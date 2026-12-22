import java.util.Scanner;
public class NumberChecker {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Number: ");
        int num = sc.nextInt();

        if(num > 0){
            System.out.println("Your number is Positive.");
        
        }else if(num < 0){
            System.out.println("Your number is Negative.");
        
        }else{
            System.out.println("Your number is Zero.");
        }

        System.out.println("What is the difference between if, else if, else ?");
        System.out.println("if: Checks the first condition.");
        System.out.println("else if: Checks another condition if the previous condition is false.");
        System.out.println("else: Executes when all previous conditions are false.");

        sc.close();
    }
}
