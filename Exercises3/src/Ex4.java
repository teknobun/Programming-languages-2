import java.util.Scanner;
public class Ex4 {

    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a number with decimals: ");
        double num = scanner.nextDouble();

        System.out.println((int)Math.floor(num));
        System.out.println((int)Math.ceil(num));

        scanner.close();
    }
}
