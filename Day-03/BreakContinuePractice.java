public class BreakContinuePractice {
    public static void main(String[] args){
        System.out.println("Task 1:\n" + //
                        "Print numbers from 1 to 20, but stop the loop when the number reaches 12. Use break.");
        for (int i = 1; i <= 20; i++) {
            if (i == 12) {
                break;
            }
            System.out.println(i);
        }
        System.out.println("Task 2:\n" + //
                        "Print numbers from 1 to 20, but skip multiples of 3. Use continue.");
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue;
            }
            System.out.println(i);
        }
        System.out.println("Task 3:\n" + //
                            "Print numbers from 1 to 20 only odd number.");
        for(int i = 1; i<=20; i++){
            if(i % 2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }    
}
