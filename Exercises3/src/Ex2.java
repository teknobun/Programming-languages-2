import java.util.Scanner;
public class Ex2 {
    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a natural number: ");
        int num1 = scanner.nextInt();

        System.out.println("Enter another natural number: ");
        int num2 = scanner.nextInt();

        int sum = num1 + num2;
        System.out.println(Math.pow(sum, 3));

        scanner.close();
    }
}
