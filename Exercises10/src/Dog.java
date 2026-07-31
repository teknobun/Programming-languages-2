public class Dog implements Speaker{
    public void speak(){
        System.out.println("woof woof!");
    }
    public void announce (String str){
        System.out.println("Bark (Translation: " + str + ")");
    }
}
