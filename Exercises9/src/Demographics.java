public class Demographics {
    public static void main(String[]args){

        Person genericPerson = new Person("Alex", 24);
        Worker softwareEng = new Worker("Peter", 44, "software engineer", 3000);

        System.out.println(genericPerson);
        System.out.println(softwareEng);

}
}
