package travel;
import java.util.ArrayList;

public class Customer extends User {
    // Attributes
    private String customerID;
    private String name;
    private String email;
    private String phone;
    private String password;
    private ArrayList<Booking> bookingHistory;
    
    // Constructor
    public Customer(String customerID, String name, String email, String phone, String password) {
        super(customerID, name, password, email);
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.password = password;
        this.bookingHistory = new ArrayList<>(); 
     
    }
    
    // Getter and Setter for customerID
    public String getCustomerID() {
        return customerID;
    }
    
    public void setCustomerID(String customerID) {
        this.customerID = customerID;
    }
    
    // Getter and Setter for bookingHistory
    public void setBookingHistory(ArrayList<Booking> bookingHistory) {
        this.bookingHistory = bookingHistory;
    }
    
    public ArrayList<Booking> getBookingHistory() {
        return bookingHistory;
    }
    
    // Additional getters and setters for other attributes
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    // Methods
    
    // Add a booking to the history
    public void addBooking(Booking b) {
        if (b != null) {
            bookingHistory.add(b);
            System.out.println("Booking added successfully for " + name + "!");
        } else {
            System.out.println("Cannot add null booking!");
        }
    }
    
    // Remove a booking by booking ID
    public void removeBooking(String bookingID) {
        boolean removed = false;
        for (int i = 0; i < bookingHistory.size(); i++) {
            Booking booking = bookingHistory.get(i);
            if (booking.getBookingID().equals(bookingID)) {
                bookingHistory.remove(i);
                removed = true;
                System.out.println("Booking with ID " + bookingID + " removed successfully!");
                break;
            }
        }
        if (!removed) {
            System.out.println("Booking with ID " + bookingID + " not found!");
        }
    }
    
    // List all bookings in history
    public void listBookingHistory() {
        if (bookingHistory.isEmpty()) {
            System.out.println("No booking history found for " + name + "!");
            return;
        }
        
        System.out.println("\n=== Booking History for Customer: " + name + " (" + customerID + ") ===");
        System.out.println("Total bookings: " + bookingHistory.size());
        System.out.println("----------------------------------------");
        
        for (int i = 0; i < bookingHistory.size(); i++) {
            Booking booking = bookingHistory.get(i);
            System.out.println((i + 1) + ". Booking ID: " + booking.getBookingID());
            System.out.println("   Date: " + booking.getDate());
            System.out.println("   Travel Package: " + booking.getTravelPackage().getDestination());
            System.out.println("   Total Price: $" + booking.getTotalPrice());
            System.out.println("   Activities Booked: " + booking.getSelectedActivities().size());
            System.out.println();
        }
        System.out.println("========================================");
    }
    
    // Print customer details
    public void printCustomerDetails() {
        System.out.println("\n=== Customer Details ===");
        System.out.println("Customer ID: " + customerID);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Number of bookings: " + bookingHistory.size());
        System.out.println("=======================");
    }
    
    // Optional: toString method for better object representation
    @Override
    public String toString() {
        return "Customer{" +
                "customerID='" + customerID + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phone='" + phone + '\'' +
                ", bookingCount=" + bookingHistory.size() +
                '}';
    }
}