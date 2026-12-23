
public class WhileLoopPractice {
    public static void main(String[] args) {
        int i = 1;
        System.out.println("Printing numbers from 1 to 10 using while loop:");
        while (i <= 10) {
            System.out.println(i);
            i++;
        }

        int j = 10;
        System.out.println("Printing numbers from 10 to 1 using while loop:");
        while (j >= 1) {
            System.out.println(j);
            j--;
        }

        int k = 1;
        System.out.println("Printing even numbers from 1 to 20 using while loop:");
        while (k <= 20) {
            if (k % 2 == 0) {
                System.out.println(k);
            }
            k++;
        }
    }    
}
