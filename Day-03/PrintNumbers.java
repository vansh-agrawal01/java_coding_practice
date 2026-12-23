public class PrintNumbers {
    public static void main(String[] args) {

        System.out.println("Printing numbers from 1 to 20:");
        for (int i = 1; i <= 20; i++) {
            System.out.println(i);
        }

        System.out.println("Printing numbers from 20 to 1:");
        for (int i = 20; i >= 1; i--) {
            System.out.println(i);
        }

        System.out.println("Printing even numbers from 1 to 20:");
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
        System.out.println("What is a loop in Java, and why do we use it? ");
        System.out.println("A loop in Java is a control structure that allows us to execute a block of code multiple times.");
    }
}
