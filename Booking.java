package travel;
import java.util.*;

public class Booking {
    

    // Attributes from UML
     private String bookingID;
    private String date;
    private Customer customer;
    private TravelPackage travelPackage;
    private Hotel selectedHotel;
    private Room selectedRoom;
    private ArrayList<Activity> selectedActivities;
    private double totalPrice;
    
    public Booking(String bookingID, Customer customer, TravelPackage travelPackage) {
        this.bookingID = bookingID;
        this.customer = customer;
        this.travelPackage = travelPackage;
        this.selectedActivities = new ArrayList<>();
        this.date = java.time.LocalDateTime.now().toString();
        this.totalPrice = 0;
    }
    
    // Simple getters
    public String getBookingID() { return bookingID; }
    public String getDate() { return date; }
    public Customer getCustomer() { return customer; }
    public TravelPackage getTravelPackage() { return travelPackage; }
    public Hotel getSelectedHotel() { return selectedHotel; }
    public Room getSelectedRoom() { return selectedRoom; }
    public ArrayList<Activity> getSelectedActivities() { return selectedActivities; }
    public double getTotalPrice() { return totalPrice; }
    
    // Simple setters
    public void setBookingID(String id) { this.bookingID = id; }
    public void setDate(String date) { this.date = date; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public void setTravelPackage(TravelPackage tp) { this.travelPackage = tp; }
    public void setSelectedHotel(Hotel hotel) { this.selectedHotel = hotel; }
    public void setSelectedRoom(Room room) { this.selectedRoom = room; }
    public void setSelectedActivities(ArrayList<Activity> activities) { this.selectedActivities = activities; }
    public void setTotalPrice(double price) { this.totalPrice = price; }
    
    // Simple methods
    public void addActivity(Activity activity) {
        selectedActivities.add(activity);
        System.out.println("Activity added: " + activity.getName());
    }
    
    public void removeActivity(Activity activity) {
        selectedActivities.remove(activity);
        System.out.println("Activity removed: " + activity.getName());
    }
    
    public void calculateTotalPrice() {
        if (travelPackage != null && selectedRoom != null) {
            totalPrice = travelPackage.calculateTotalPrice(selectedRoom, selectedActivities);
        }
    }
    
    public void printBookingDetails() {
        System.out.println("=== BOOKING DETAILS ===");
        System.out.println("Booking ID: " + bookingID);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Package: " + travelPackage.getDestination());
        System.out.println("Total: $" + totalPrice);
        System.out.println("Activities: " + selectedActivities.size());
    }
}