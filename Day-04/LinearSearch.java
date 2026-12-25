import java.util.Scanner;
public class LinearSearch{
    public static void main(String[] args) {
      
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
      
        int[] nums = new int[n];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
      
        System.out.println("--------- Linear search using for loop in Array ---------");
        System.out.print("Enter the element to search for: ");
        int target = sc.nextInt();
      
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){
                System.out.println("Element found at index: " + i);
                System.out.println("Element found at position: " + (i + 1));
                return;
            }
        }
      
        System.out.println("Element not found in the array.");
      
        System.out.print("Interview question: Why did you use return?");
        System.out.println("Answer: Because we want to exit the program after finding the element.");

        sc.close();
    }
}
