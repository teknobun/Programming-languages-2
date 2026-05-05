public class Person extends Unit{

    public Person(String name){
        super(name);
    }

    @Override
    public void print(int level){
        System.out.println("  ".repeat(level) + name);
    }
}
