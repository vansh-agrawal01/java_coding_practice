public class DoWhilePractice {
    public static void main(String[] args) {
        int i = 1;
        System.out.println("Printing numbers from 1 to 10 using do-while loop:");
        do {
            System.out.println(i);
            i++;
        } while (i <= 10);

        int j = 10;
        System.out.println("Printing numbers from 10 to 1 using do-while loop:");
        do {
            System.out.println(j);
            j--;
        } while (j >= 1);

        int k = 1;
        System.out.println("Printing even numbers from 1 to 20 using do-while loop:");
        do {
            if (k % 2 == 0) {
                System.out.println(k);
            }
            k++;
        } while (k <= 20);

        System.out.println("Demonstrating do-while loop with a condition that is false initially:");
        int n = 10;

        do {
            System.out.println(n);
            n++;
        } while (n < 5);
    }    
}
