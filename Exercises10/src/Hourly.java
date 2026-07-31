public class Hourly extends StaffMember implements Payable{
    private double payRate;
    private int hoursWorked;

    public double pay(){
        double payment = payRate + hoursWorked;
        hoursWorked = 0;
        return payment;
    }
}
