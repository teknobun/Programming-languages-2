public class Dog {

    private String name;
    private int age;


    public Dog(String initialName, int initialAge) {
       name = initialName;
       age = initialAge;
    }

    public String getName(){
       return name;
    }

    public void setAge(int newAge){
        age = newAge;
    }

    public int getPersonYears(){
        return age * 7;
    }

    public String toString(){
        return "Name: " + name + ", Age: " + age;
    }
}

