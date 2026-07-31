import java.util.Scanner;
import java.util.Random;

public class Ex1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        int randomNum = random.nextInt(10, 100);


        System.out.println("Enter your first name: ");
        String firstName = scanner.next();

        System.out.println("Enter your last name: ");
        String lastName = scanner.next();

        String lowerCase = firstName.toLowerCase();
        System.out.println("First name: " + firstName.charAt(0));
        System.out.println("Last name: " + lastName.substring(0, 5));
        System.out.println("Random number: " + randomNum);

        scanner.close();
    }
}


