import java.util.Scanner;
public class CountOccurence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
      
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
      
        int[] nums = new int[n];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
      
        System.out.println("--------- Count Occurrence of an Element in Array ---------");
        System.out.print("Enter the element to count occurrences for: ");
        int target = sc.nextInt();// 25
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == target){  
                count++;   //1
            }
        }
        if(count > 0){
            System.out.println("Element " + target + " occurs " + count + " times in the array.");
        } else {
            System.out.println("Element " + target + " does not occur in the array.");
        }
      
        sc.close();
    }
}
