import java.util.Scanner;

public class ex3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String continueChoice;

        do {
            System.out.print("Enter text: ");
            String input = scanner.nextLine();

            String cleaned = "";
            for (int i = 0; i < input.length(); i++) {
                char c = input.charAt(i);
                if (Character.isLetterOrDigit(c)) {
                    cleaned += Character.toLowerCase(c);
                }
            }

            String reversed = "";
            for (int i = cleaned.length() - 1; i >= 0; i--) {
                reversed += cleaned.charAt(i);
            }

            if (!cleaned.isEmpty() && cleaned.equals(reversed)) {
                System.out.println("Yes, it is a palindrome.");
            } else {
                System.out.println("No, it is not a palindrome.");
            }

            System.out.print("Do you want to check another text? (yes/no): ");
            continueChoice = scanner.nextLine().toLowerCase();

        } while (continueChoice.equals("yes"));

        scanner.close();
    }
}