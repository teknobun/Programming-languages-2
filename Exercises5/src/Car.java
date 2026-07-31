public class Car {

    private String make;
    private String model;
    private int year;


    public Car(String make, String model, int year) {

        this.make = make;
        this.model = model;
        this.year = year;
    }

    public String getMake(){
        return make;
    }
    public String getModel(){
        return model;
    }
    public int getYear(){
        return year;
    }
    public boolean isAntique(){
        int carAge = 2026 - year;
        return carAge > 45;
    }
    public String toString(){
        String description = year + " " + make + " " + model;

        if(isAntique()){
            return description + " (This car is antique)";
        } else {
            return description + " (Modern vehicle)";
        }
    }
}
