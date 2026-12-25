import java.util.Scanner;
public class CountOccurence {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
      
        int[] nums = new int[n];
        System.out.println("Enter the elements of the array: ");
        for(int i=0; i<n; i++){
            nums[i] = sc.nextInt();
        }
      
        System.out.println("Enter the number to count its occurrences: ");
        int target = sc.nextInt();
        int count = 0;
      
        for(int i=0; i<n; i++){
            if (nums[i] == target) {
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Element not found.");
        } else {
            System.out.println("Total occurrences: " + count);
        }
        sc.close();
    }
}
