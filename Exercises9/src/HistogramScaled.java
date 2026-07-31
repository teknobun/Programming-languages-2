import java.io.*;
import java.util.Scanner;

public class HistogramScaled {
    public static void main(String[] args) throws IOException {
        int[] ranges = new int[10];
        Scanner keyboard = new Scanner(System.in);

        System.out.print("Enter filename: ");
        String fileName = keyboard.nextLine();
        File inputFile = new File(fileName);
        Scanner fileScan = new Scanner(inputFile);


        while(fileScan.hasNextInt()) {
            int val = fileScan.nextInt();
            if(val >= 1 && val <= 100){
                ranges[(val - 1) / 10]++;
            }
        }
        fileScan.close();

        System.out.println("\n--- Scaled Histogram (1 * = 5 values) ---");
        for (int i = 0; i < ranges.length; i++) {
            int lower = (i * 10) + 1;
            int upper = (i + 1) * 10;
            System.out.print(lower + " - " + upper + "\t| ");

            int numStars = ranges[i] / 5;

            for (int star = 0; star < numStars; star++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}