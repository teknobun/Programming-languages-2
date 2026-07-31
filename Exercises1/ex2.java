import java.util.Scanner;
public class ex2 {
    public static void main (String[] args){
     Scanner scanner = new Scanner(System.in);
        
     System.out.println("Enter time in seconds: ");
     int seconds = scanner.nextInt();


     int hrs = seconds / 3600;
     int mins = (seconds % 3600) / 60;
     int secs = seconds % 60;

     System.out.println("Time period of " + seconds + " seconds " + "is " + hrs + ":" + mins + ":" + secs + " expressed in hours/minutes/seconds.");
     scanner.close();
    }
}
