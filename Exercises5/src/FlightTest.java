public class FlightTest {
    public static void main(String[]args){
        Flight flight1 = new Flight("Iberia", "HEL", "MAD", "AY1661");
        Flight flight2 = new Flight("Finnair", "HEL", "JFK", "AY005");

        flight1.setDestination("LHR");

        System.out.println(flight1.getOrigin());



    }
}
