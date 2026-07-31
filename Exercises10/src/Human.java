public class Human implements Speaker {
    public void speak() {
        System.out.println("Hello!");
    }

    public void announce(String str) {
        System.out.println("The human says: " + str);
    }
}