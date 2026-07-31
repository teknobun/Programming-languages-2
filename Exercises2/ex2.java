import java.util.Random;
import java.util.Scanner;
public class ex2 {
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
     Random random = new Random();
     
    boolean keepPlaying = true;

    while (keepPlaying) {
        int n1 = random.nextInt(10);
        int n2 = random.nextInt(10);
        int n3 = random.nextInt(10);
        System.out.println(n1 + " " + n2 + " " + n3);

     if (n1 == n2 && n2 == n3) {
        System.out.println("You win!"); 
        } else if (n1 == n2 || n1 == n3 || n2 == n3) {
        System.out.println("Two numbers match!");
        } else {
        System.out.println("No matches.");
     }
        System.out.println("Do you want to play again? (y/n)");
        String response = scanner.nextLine();
        if (!response.equalsIgnoreCase("y")) {
            keepPlaying = false;
        }
    } scanner.close();
}
}