import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class ex3 {

    public static void main (String[]args)throws FileNotFoundException {
    Scanner scanner = new Scanner(System.in);

    File file1 = new File("file1.txt");
    Scanner fileScanner1 = new Scanner(file1);
    File file2 = new File("file2.txt");
    Scanner fileScanner2 = new Scanner(file2);

    while (fileScanner1.hasNextLine() && fileScanner2.hasNextLine()) {
        String line1 = fileScanner1.nextLine();
        String line2 = fileScanner2.nextLine();

        if (!line1.equals(line2)) {
            System.out.println("Difference found");
            System.out.println("File1: " + line1);
            System.out.println("File2: " + line2);
        }
            
    }
    fileScanner1.close();
    fileScanner2.close();
 }
}