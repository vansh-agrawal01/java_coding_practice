import java.util.Scanner;

public class FindDuplicateElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        boolean foundDuplicate = false;

        System.out.println("Duplicate elements:");

        for (int i = 0; i < n; i++) {

            // Step 1: Check whether the element appeared earlier
            boolean duplicate = false;

            for (int k = 0; k < i; k++) {
                if (nums[i] == nums[k]) {
                    duplicate = true;
                    break;
                }
            }

            // Step 2: Skip if the element was already processed
            if (duplicate) {
                continue;
            }

            // Step 3: Check whether the current element has duplicates
            for (int j = i + 1; j < n; j++) {
                if (nums[i] == nums[j]) {
                    System.out.println(nums[i]);
                    foundDuplicate = true;
                    break;
                }
            }
        }

        if (!foundDuplicate) {
            System.out.println("No duplicate elements found.");
        }

        sc.close();
    }
}
