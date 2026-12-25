import java.util.Scanner;
public class SecondLargestElement {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for(int i=0; i<n; i++){
            System.out.println("Enter the " + (i+1) + " elements of the array: ");
            arr[i] = sc.nextInt();
        }
      
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
      
        for(int i=0; i<n; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            } else if(arr[i] > secondMax && arr[i] != max){
                secondMax = arr[i];
            }
        }
      
        System.out.println("The second largest element in the array is: " + secondMax);
        sc.close();
    }
}
