import java.util.Scanner;
public class userInputProgram {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("------- User Input Program -------");
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your age: ");
        int age = sc.nextInt();
        sc.nextLine(); // Consume the newline character left by nextInt()
        System.out.print("Enter your college name: ");
        String collegeName = sc.nextLine();
        System.out.print("Enter your Java marks: ");
        int javaMarks = sc.nextInt();
        sc.nextLine(); // Consume the newline character left by nextInt()
        System.out.println("------- Student Information -------");
        System.out.println("");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College Name: " + collegeName);
        System.out.println("Java Marks: " + javaMarks);
        System.out.println("Q. Why do we use the Scanner class in Java?");
        System.out.println("A. The Scanner class in Java is used to read input from various sources,");
        System.out.println(" including user input from the console. It provides methods to read different types of data,");
        System.out.println(" such as strings, integers, and floating-point numbers, making it easier to handle user input in a program.");
        sc.close();
    }
}
