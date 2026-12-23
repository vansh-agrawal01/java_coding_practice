public class ArrayBasics {
    public static void main(String[] args){

        System.out.println("Task 1:\n" + //
                                            "1. Create an integer array containing 5 numbers.\n" + //
                                            "2. Print the first element.\n" + //
                                            "3. Print the third element.\n" + //
                                            "4. Print the last element.\n" + //
                                            "5. Print the total number of elements.");
        int [] numbers = {10, 20, 30, 40, 50};
        System.out.println("First element: " + numbers[0]);
        System.out.println("Third element: " + numbers[2]);
        System.out.println("Last element: " + numbers[numbers.length - 1]);
        System.out.println("Total number of elements: " + numbers.length);

        System.out.println(" Interview Question: What is an array in Java, and why do we use it?");
        System.out.println("An array in Java is a data structure that allows us to store multiple values of the same type in a single variable.");
        System.out.println("We use arrays to efficiently manage and manipulate collections of data, such as lists of numbers, strings, or objects.");
    }
}
