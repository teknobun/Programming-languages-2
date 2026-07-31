import java.util.Scanner;
import java.util.Random;
public class ex4 {

    public static void main(String[]args){
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int wins = 0;
        int losses = 0;
        int ties = 0;
        String playAgain = "y";

    while (playAgain.equalsIgnoreCase("y")){
        int computerChoice = random.nextInt(3);

        System.out.println("Enter 0 for Rock, 1 for Paper, 2 for Scissors: ");
        int userChoice = scanner.nextInt();
        System.out.println("Computer chose: " + computerChoice);

        if (userChoice == computerChoice){
            System.out.println("It's a tie!");
            ties++;
        } else if ((userChoice == 0 && computerChoice == 2) ||
                   (userChoice == 1 && computerChoice == 0) ||
                   (userChoice == 2 && computerChoice == 1)){
            System.out.println("You win!");
            wins++;
        } else {
            System.out.println("You lose!");
            losses++;
        }
        System.out.println("Play again? (y/n): ");
        playAgain = scanner.next();
    }
    System.out.println("Final Results:");
    System.out.println("Wins: " + wins);
    System.out.println("Losses: " + losses);
    System.out.println("Ties: " + ties);
    
    scanner.close();
    }
}

/*static void helperMethod() {
This is a placeholder for any additional methods if needed in the future.
int wins = 0, losses = 0, ties = 0;
int computerChoice, userChoice, winner = 0; } 
*/


