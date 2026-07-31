import java.io.*;
import java.util.*;
public class E1 {
    public static void main(String[] args) throws IOException
    {
        Random gen = new Random();
        Scanner scan = new Scanner(System.in);

        System.out.print("Give file name: ");
        String fileName = scan.nextLine();

        System.out.print("Give number count: ");
        int numValues = scan.nextInt();

        PrintWriter out = new PrintWriter(fileName);

        for (int count=1; count <= numValues; count++)
        {
            out.print((gen.nextInt(100) + 1) + " ");
        }

        out.close();
    }
}
