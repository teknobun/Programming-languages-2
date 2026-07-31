public class RationalTest {
    public static void main(String[] args) {
        RationalNumber r1 = new RationalNumber(1, 2);
        RationalNumber r2 = new RationalNumber(3, 4);
        RationalNumber r3 = new RationalNumber(100, 200);

        RationalNumber r4 = new RationalNumber(10000, 20001);

        System.out.println("Comparing " + r1 + " to " + r2 + ": " + r1.compareTo(r2));
        System.out.println("Comparing " + r1 + " to " + r3 + ": " + r1.compareTo(r3));
        System.out.println("Comparing " + r1 + " to " + r4 + " (near match): " + r1.compareTo(r4));
        }
    }

