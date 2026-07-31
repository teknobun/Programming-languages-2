public class CoinTest {
    public static void main(String[] args) {
        // Create an array of MonetaryCoins (e.g., a Quarter, a Dime, and a Nickel)
        MonetaryCoin[] coins = new MonetaryCoin[3];
        coins[0] = new MonetaryCoin(25);
        coins[1] = new MonetaryCoin(10);
        coins[2] = new MonetaryCoin(5);

        int totalValue = 0;

        for (MonetaryCoin c : coins) {
            // Demonstrate flipping (inherited method)
            c.flip();

            // Show the result and value
            System.out.println("Coin with value " + c.getValue() + " flipped to: " + c);

            // Add up the values
            totalValue += c.getValue();
        }

        System.out.println("\nTotal value of coins: " + totalValue);
    }
}