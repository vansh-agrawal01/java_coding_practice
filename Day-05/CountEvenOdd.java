import java.util.Scanner;

public class CountEvenOdd {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        // Taking array elements from the user
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < nums.length; i++) {
            nums[i] = sc.nextInt();
        }

        int evenCount = 0;
        int oddCount = 0;

        System.out.print("Even numbers: ");

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 0) {
                evenCount++;
                System.out.print(nums[i] + " ");
            }
        }

        System.out.println();

        System.out.print("Odd numbers: ");

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 != 0) {
                oddCount++;
                System.out.print(nums[i] + " ");
            }
        }

        System.out.println("\nTotal even numbers: " + evenCount);
        System.out.println("Total odd numbers: " + oddCount);

        sc.close();
    }
}
