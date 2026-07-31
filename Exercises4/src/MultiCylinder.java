public class MultiCylinder {

    public static void main (String[]args){

        var myCylinder = new Cylinder(5.0, 10.0);

    System.out.println(myCylinder.toString());
    System.out.println("Volume is : " + myCylinder.getVolume());
    System.out.println("Surface are is: " + myCylinder.surfaceArea());


    }
}
