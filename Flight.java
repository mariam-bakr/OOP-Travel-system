package travel;

import java.text.SimpleDateFormat;
import java.util.Date;
public class Flight {
    

    private String flightID;
    private String airline;
    private Date date;
    private double price;
    private String destination;
    
    public Flight(String flightID, String airline, Date date, double price, String destination) {
        this.flightID = flightID;
        this.airline = airline;
        this.date = date;
        this.price = price;
        this.destination = destination;
    }
    
    // Simple getters
    public String getFlightID() { return flightID; }
    public String getAirline() { return airline; }
    public Date getDate() { return date; }
    public double getPrice() { return price; }
    public String getDestination() { return destination; }
    
    // Simple setters
    public void setFlightID(String id) { this.flightID = id; }
    public void setAirline(String airline) { this.airline = airline; }
    public void setDate(Date date) { this.date = date; }
    public void setPrice(double price) { this.price = price; }
    public void setDestination(String dest) { this.destination = dest; }
    
    // Simple print method
    public void printFlightDetails() {
        System.out.println("Flight: " + flightID);
        System.out.println("Airline: " + airline);
        System.out.println("To: " + destination);
        System.out.println("Date: " + date);
        System.out.println("Price: $" + price);
    }

}