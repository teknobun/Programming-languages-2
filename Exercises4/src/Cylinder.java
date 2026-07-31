public class Cylinder {

    private double radius;
    private double height;

    public Cylinder(double radius, double height){

        this.radius = radius;
        this.height = height;
    }

    public double getRadius(){
        return radius;
    }

    public double getHeight(){
        return height;
    }

    public double getVolume(){
        return Math.PI * radius * radius * height;
    }

    public double surfaceArea(){
        return (2 * Math.PI * radius * height) + (2 * Math.PI * radius * radius);
    }

    public String toString() {
        return "This cylinder has a radius of " + radius + " and a height of " + height;
    }
}

