import java.util.Scanner;
import java.io.File;
import java.io.IOException;

public class Histogram {
    public static void main(String[]args) throws IOException{

        int[] ranges = new int[10]; //10 buckets for 10 ranges
        Scanner scanner = new Scanner(System.in);

        //Identify file
        System.out.println("Enter the name of the input file: ");
        String fileName = scanner.nextLine();
        File inputFile = new File(fileName);

        //Read file
        Scanner fileScan = new Scanner(inputFile);
        while(fileScan.hasNextInt()) {
            int val = fileScan.nextInt();

            //Check if value is in range 1-100
            if(val >= 1 && val <= 100){
                ranges[(val - 1) / 10]++;
            }
        }
            scanner.close();

        System.out.println("---Histogram results---");
        for (int i = 0; i < ranges.length; i ++){
            int lower = (i * 10) + 1;
            int upper = (i + 1) * 10;;

            System.out.print(lower + " - " + upper + "\t|");

        for (int star = 0; star < ranges[i]; star++){
            System.out.print("*");
        }
        System.out.println();
        }
    }
}
