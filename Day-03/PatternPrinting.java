public class PatternPrinting {
    public static void main(String[] args){
        System.out.println("Task 1:\n" + //
                        "Print a square pattern of asterisks with 3 rows and 3 columns.");
        for(int i = 1; i <= 3; i++){
            for(int j = 1; j <= 3; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Task 2:\n" + //
                        "Print a right-angled triangle pattern of asterisks with 5 rows.");
        for(int i=0; i<5; i++){
            for(int j=0; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Task 3:\n" + //
                        "Print an inverted right-angled triangle pattern of asterisks with 5 rows.");
        for(int i=5; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Task 4:\n" + //
                    "Print 1 to 5 numbers in a pyramid pattern.");
        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println("Task 5: Inverted Number Triangle");
        for(int i=5; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
        System.out.println("Task 6: Increasing and Decreasing Star Pattern");
        for(int i=1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println("Interview question: What is a nested loop in Java?");
        System.out.println("A nested loop in Java is a loop inside another loop.");
        System.out.println("The inner loop executes completely for every iteration of the outer loop.");
        System.out.println(" Nested loops are commonly used for patterns, matrices, and multidimensional arrays.");
    }
}
