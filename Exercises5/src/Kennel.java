public class Kennel {

    public static void main(String[]args){
        Dog dog1 = new Dog("Pablo", 4);
        Dog dog2 = new Dog("Luna", 2);

        System.out.println(dog1);
        System.out.println(dog2);

        dog1.setAge(5);

        System.out.println("Updated" + dog1.getName() + ": " + dog1);
    }
}
