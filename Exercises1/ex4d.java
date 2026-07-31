public class ex4d {
    public static void main(String[] args) {
        int maxRows = 5;
    
        for (int i = 1; i <= maxRows; i++){
            for (int j = 1; j <= maxRows - i; j++)
                System.out.print(" ");
            for (int k = 1; k <= (2 * i - 1); k++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = maxRows - 1; i >= 1; i--) {
            for (int j = 1; j <= maxRows - i; j++) System.out.print(" ");
            for (int k = 1; k <= (2 * i - 1); k++) System.out.print("*");
            System.out.println();
        }
    }
}
