public class Worker extends Person{
    private String occupation;
    private double income;

    public Worker(String name, int age, String occupation, double income){
        super(name, age);
        this.occupation = occupation;
        this.income = income;
    }
    @Override
    public String toString(){
        return super.toString() + ", occupation: " + occupation + ", income: " + income;
    }

}
