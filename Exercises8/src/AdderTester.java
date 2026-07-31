public class AdderTester {
    public static void main(String[] args) {
        System.out.println("--- Testing the Adder Class ---");

        int intResult = Adder.add(3, 4);
        System.out.println("Integer Test: " + intResult);


        double doubleResult = Adder.add(4.555, 6.5677);
        System.out.println("Double Test: " + doubleResult);


        String stringResult = Adder.add("Hello", " world");
        System.out.println("String Test: " + stringResult);


        char charResult = Adder.add('f', 'c');
        System.out.println("Character Test: " + charResult);
    }
}