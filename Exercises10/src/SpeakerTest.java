public class SpeakerTest {

    public static void main(String[]args){
        Speaker[]speakers = new Speaker[3];
        speakers[0] = new Human();
        speakers[1] = new Dog();
        speakers[2] = new PhilosophyStudent();

        for(Speaker s : speakers){
            s.speak();
            s.announce("Java interfaces");
            System.out.println("--------------");

        }
    }
}
