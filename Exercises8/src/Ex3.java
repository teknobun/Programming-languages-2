import java.util.Scanner;
public class Ex3 {
    public static void main(String[] args) {
        int[] count = new int[51];
        Scanner scanner = new Scanner(System.in);

        final int OFFSET = 25;

        System.out.println("Enter integers between -25 and 25 (outside range to stop):");
        int number = scanner.nextInt();

        while (number >= -25 && number <= 25) {

            count[number + OFFSET]++;

            number = scanner.nextInt();
        }

        System.out.println("\nResults:");
        System.out.println("Value\tOccurrences");
        System.out.println("-----\t-----------");

        for (int i = 0; i < count.length; i++) {

            if (count[i] > 0) {
                int actualNumber = i - OFFSET;
                System.out.println(actualNumber + "\t" + count[i]);
            }
        }
    }
}