public class studentMarksCalculator {
    public static void main(String[] args){
        // Example implementation - replace with actual student marks calculation logic
        System.out.println("------- Student Marks Calculator -------");
        String studentName = "Vansh Agrawal";
        int english = 93;
        int math = 88;
        int computerScience = 95;
        int total = english + math + computerScience;
        double average = total / 3.0;
        double percentage = (total / 300.0) * 100;
        System.out.println("Student Name: " + studentName);
        System.out.println("English Marks: " + english);
        System.out.println("Math Marks: " + math);
        System.out.println("Computer Science Marks: " + computerScience);
        System.out.println("Total Marks: " + total);
        System.out.println("Average Marks: " + average);
        System.out.println("Percentage: " + percentage);
        System.out.println("What is the difference between int, double, String, char and boolean in Java?");
        System.out.println("In Java, int is a data type used to store integer values,");
        System.out.print("double is used to store decimal values,");
        System.out.print("String is used to store a sequence of characters,");
        System.out.print("char is used to store a single character,");
        System.out.print("and boolean is used to store true or false values.");
    }
}
