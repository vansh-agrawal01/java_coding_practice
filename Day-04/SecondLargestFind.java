import java.util.Scanner;
public class SecondLargestFind {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
      
        System.out.print("Enter the number of elements in the array: ");
        int n = sc.nextInt();
      
        int[] nums = new int[n];
        System.out.print("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
      
        System.out.println("--------- Find Second Largest Element in Array ---------");
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] > largest){
                secondLargest = largest;
                largest = nums[i];
            } else if(nums[i] > secondLargest && nums[i] != largest){
                secondLargest = nums[i];
            }
        }

        if(secondLargest == Integer.MIN_VALUE){
            System.out.println("There is no second largest element in the array.");
        } else {
            System.out.println("The second largest element in the array is: " + secondLargest);
        }
        System.out.println("------------------------------------------------------------------");
        sc.close();
    }
}
