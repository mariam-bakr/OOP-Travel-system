package travel;

import java.util.*;
public class TravelPackage {
   
           private String packageID;
    private String destination;
    private int durationDays;
    private double basePrice;
    private ArrayList<Hotel> hotels;
    private ArrayList<Activity> activities;
    private Flight flight;
    private double totalPrice;
    
    public TravelPackage(String packageID, String destination, int durationDays, double basePrice) {
        this.packageID = packageID;
        this.destination = destination;
        this.durationDays = durationDays;
        this.basePrice = basePrice;
        this.hotels = new ArrayList<>();
        this.activities = new ArrayList<>();
        this.totalPrice = basePrice;
    }
    
    // Simple getters
    public String getPackageID() { return packageID; }
    public String getDestination() { return destination; }
    public int getDurationDays() { return durationDays; }
    public double getBasePrice() { return basePrice; }
    public ArrayList<Hotel> getHotels() { return hotels; }
    public ArrayList<Activity> getActivities() { return activities; }
    public Flight getFlight() { return flight; }
    public double getTotalPrice() { return totalPrice; }
    
    // Simple setters
    public void setPackageID(String id) { this.packageID = id; }
    public void setDestination(String dest) { this.destination = dest; }
    public void setDurationDays(int days) { this.durationDays = days; }
    public void setBasePrice(double price) { this.basePrice = price; }
    public void setFlight(Flight flight) { this.flight = flight; }
    public void setTotalPrice(double price) { this.totalPrice = price; }
    
    // Simple methods
    public double calculateTotalPrice(Room room, ArrayList<Activity> selectedActivities) {
        double total = basePrice;
        
        if (flight != null) {
            total += flight.getPrice();
        }
        
        if (room != null) {
            total += room.getPrice() * durationDays;
        }
        
        if (selectedActivities != null) {
            for (Activity activity : selectedActivities) {
                total += activity.getPrice();
            }
        }
        
        this.totalPrice = total;
        return total;
    }
    
    public void printPackageDetails() {
        System.out.println("Package: " + packageID);
        System.out.println("Destination: " + destination);
        System.out.println("Duration: " + durationDays + " days");
        System.out.println("Total Price: $" + totalPrice);
        
        if (flight != null) {
            System.out.println("Flight: " + flight.getAirline() + " to " + flight.getDestination());
        }
        
        System.out.println("Hotels: " + hotels.size());
        System.out.println("Activities: " + activities.size());
    }

}