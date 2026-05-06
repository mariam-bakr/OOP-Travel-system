package travel;
import java.util.*;
import java.text.SimpleDateFormat;

public class TravelAgent  extends User{
    
     // Attributes from UML
     private String agentID;
    private ArrayList<Booking> handledBookings;
    private double totalRevenue;
    
    public TravelAgent(String agentID, String username, String password, String email) {
       
        super(agentID, username, password, email); 
        this.agentID = agentID;
        this.handledBookings = new ArrayList<>();
        this.totalRevenue = 0;
    }
    
    
   
    // Simple getters
    public String getAgentID() { return agentID; }
    public ArrayList<Booking> getHandledBookings() { return handledBookings; }
    public double getTotalRevenue() { return totalRevenue; }
    
    // Simple setters
    public void setAgentID(String id) { this.agentID = id; }
    public void setHandledBookings(ArrayList<Booking> bookings) { this.handledBookings = bookings; }
    public void setTotalRevenue(double revenue) { this.totalRevenue = revenue; }
    
    // Simple methods from UML
    public void calculateBudget(Booking booking) {
        booking.calculateTotalPrice();
        System.out.println("Budget calculated: $" + booking.getTotalPrice());
    }
    
    public void addHandledBooking(Booking booking) {
        handledBookings.add(booking);
        totalRevenue += booking.getTotalPrice();
        System.out.println("Booking added to agent!");
    }
    
    public void listHandledBookings() {
        System.out.println("Bookings handled by Agent " + agentID + ":");
        for (Booking booking : handledBookings) {
            System.out.println("- " + booking.getBookingID() + ": $" + booking.getTotalPrice());
        }
        System.out.println("Total Revenue: $" + totalRevenue);
    }

}