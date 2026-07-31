public class Lights {
    public static void main (String[]args){

        var myBulb = new Bulb();

        myBulb.setOn();

        System.out.println("Is it on? " + myBulb.getStatus());

    }
}
