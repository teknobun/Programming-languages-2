public class Flight {
    private String airlineName;
    private String origin;
    private String destination;
    private String flightNumber;

    public Flight(String airlineName, String origin, String destination, String flightNumber){

        this.airlineName = airlineName;
        this.origin = origin;
        this.destination = destination;
        this.flightNumber = flightNumber;

    }
    public String getAirlineName(){
        return airlineName;
    }
    public String getOrigin(){
        return origin;
    }
    public String getDestination(){
        return destination;
    }
    public String getFlightNumber(){
        return flightNumber;
    }

    public void setAirlineName(String airlineName){
        this.airlineName = airlineName;
    }
    public void setOrigin(String origin){
        this.origin = origin;
    }
    public void setDestination(String destination){
        this.destination = destination;
    }
    public void setFlightNumber(String flightNumber){
        this.flightNumber = flightNumber;
    }

    public String toString(){
        return airlineName + " Flight " + flightNumber + " from " + origin + " to " + destination;
    }
}

