import java.util.Scanner;
public class Ex2 {

    public static void main(String[] args) {

        int[] count = new int[51];
        Scanner scanner = new Scanner(System.in);


        System.out.println("Enter a number: ");
        int number = scanner.nextInt();

        while(number>= 0 && number <=50){
            count[number]++;
            System.out.println("Enter a number outside 0-50 to stop");
            number = scanner.nextInt();
        }

        for (int i = 0; i < count.length; i++){
            if (count[i] > 0){
                System.out.println(i + " occurred " + count[i] + " times ");
            }
        }
    }

}