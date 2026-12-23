public class ArrayTraversal {
    public static void main(String[] args){
        int sum = 0;
        int [] numbers = {1, 2, 3, 4, 5};
        for(int i = 0; i < numbers.length; i++){
            System.out.println(numbers[i]);
            sum += numbers[i];
        }
        System.out.println("Sum of all elements: " + sum);

        for(int i = numbers.length - 1; i >= 0; i--){
            System.out.println(numbers[i]);
        }

        System.out.println("Interview question: What is the difference between an array's index and its length?");
        System.out.println("An array index represents the position of an element, starting from 0.");
        System.out.println(" Array length represents the total number of elements in the array.");
        System.out.println("Therefore, the last valid index is always length minus one.");
    }
}
