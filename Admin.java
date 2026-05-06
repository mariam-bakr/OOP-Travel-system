package travel;

import java.util.ArrayList;

public class Admin extends User{
    
    // Attributes from UML
    private String adminID;
    private String name;
    private String email;
    private String password;
    private ArrayList<TravelPackage> travelPackages;
    private ArrayList<Customer> customers;
    private ArrayList<Booking> bookings;
    
    // Constructor from UML
    public Admin(String adminID, String name, String email, String password) {
         super(adminID, name, password, email); 
        this.adminID = adminID;
        this.name = name;
        this.email = email;
        this.password = password;
        this.travelPackages = new ArrayList<>();
        this.customers = new ArrayList<>();
        this.bookings = new ArrayList<>();
    }
    
    // Getters and setters from UML
    public String getAdminID() {
        return adminID;
    }
    
    public void setAdminID(String adminID) {
        this.adminID = adminID;
    }
    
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
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public ArrayList<TravelPackage> getTravelPackages() {
        return travelPackages;
    }
    
    public void setTravelPackages(ArrayList<TravelPackage> travelPackages) {
        this.travelPackages = travelPackages;
    }
    
    public ArrayList<Customer> getCustomers() {
        return customers;
    }
    
    public void setCustomers(ArrayList<Customer> customers) {
        this.customers = customers;
    }
    
    public ArrayList<Booking> getBookings() {
        return bookings;
    }
    
    public void setBookings(ArrayList<Booking> bookings) {
        this.bookings = bookings;
    }
    
    // Travel Packages Management
    public void addTravelPackage(TravelPackage pkg) {
        if (pkg != null) {
            travelPackages.add(pkg);
            System.out.println("Travel package added: " + pkg.getDestination());
        }
    }
    
    public void editTravelPackage(String id, TravelPackage updated) {
        for (int i = 0; i < travelPackages.size(); i++) {
            TravelPackage pkg = travelPackages.get(i);
            if (pkg.getPackageID().equals(id)) {
                travelPackages.set(i, updated);
                System.out.println("Travel package updated: " + id);
                return;
            }
        }
        System.out.println("Travel package not found with ID: " + id);
    }
    
    public void removeTravelPackage(String id) {
        for (int i = 0; i < travelPackages.size(); i++) {
            TravelPackage pkg = travelPackages.get(i);
            if (pkg.getPackageID().equals(id)) {
                travelPackages.remove(i);
                System.out.println("Travel package removed: " + id);
                return;
            }
        }
        System.out.println("Travel package not found with ID: " + id);
    }
    
    public TravelPackage searchTravelPackage(String field, String value) {
        for (TravelPackage pkg : travelPackages) {
            switch (field.toLowerCase()) {
                case "id":
                    if (pkg.getPackageID().equalsIgnoreCase(value)) return pkg;
                    break;
                case "destination":
                    if (pkg.getDestination().toLowerCase().contains(value.toLowerCase())) return pkg;
                    break;
                default:
                    System.out.println("Invalid search field for travel package");
            }
        }
        System.out.println("Travel package not found with " + field + " = " + value);
        return null;
    }
    
    public void listAllTravelPackages() {
        System.out.println("\n=== ALL TRAVEL PACKAGES ===");
        if (travelPackages.isEmpty()) {
            System.out.println("No travel packages available.");
            return;
        }
        for (int i = 0; i < travelPackages.size(); i++) {
            TravelPackage pkg = travelPackages.get(i);
            System.out.println((i + 1) + ". ID: " + pkg.getPackageID() + 
                             ", Destination: " + pkg.getDestination());
        }
    }
    
    // Customers Management
    public void addCustomer(Customer customer) {
        if (customer != null) {
            customers.add(customer);
            System.out.println("Customer added: " + customer.getName());
        }
    }
    
    public void editCustomer(String id, Customer updated) {
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            if (customer.getCustomerID().equals(id)) {
                customers.set(i, updated);
                System.out.println("Customer updated: " + id);
                return;
            }
        }
        System.out.println("Customer not found with ID: " + id);
    }
    
    public void removeCustomer(String id) {
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            if (customer.getCustomerID().equals(id)) {
                customers.remove(i);
                System.out.println("Customer removed: " + id);
                return;
            }
        }
        System.out.println("Customer not found with ID: " + id);
    }
    
    public Customer searchCustomer(String field, String value) {
        for (Customer customer : customers) {
            switch (field.toLowerCase()) {
                case "id":
                    if (customer.getCustomerID().equalsIgnoreCase(value)) return customer;
                    break;
                case "name":
                    if (customer.getName().toLowerCase().contains(value.toLowerCase())) return customer;
                    break;
                case "email":
                    if (customer.getEmail().equalsIgnoreCase(value)) return customer;
                    break;
                default:
                    System.out.println("Invalid search field for customer");
            }
        }
        System.out.println("Customer not found with " + field + " = " + value);
        return null;
    }
    
    public void listAllCustomers() {
        System.out.println("\n=== ALL CUSTOMERS ===");
        if (customers.isEmpty()) {
            System.out.println("No customers registered.");
            return;
        }
        for (int i = 0; i < customers.size(); i++) {
            Customer customer = customers.get(i);
            System.out.println((i + 1) + ". ID: " + customer.getCustomerID() + 
                             ", Name: " + customer.getName() + 
                             ", Email: " + customer.getEmail());
        }
    }
    
    // Bookings Management
    public void addBooking(Booking b) {
        if (b != null) {
            bookings.add(b);
            System.out.println("Booking added: " + b.getBookingID());
        }
    }
    
    public void editBooking(String id, Booking updated) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            if (booking.getBookingID().equals(id)) {
                bookings.set(i, updated);
                System.out.println("Booking updated: " + id);
                return;
            }
        }
        System.out.println("Booking not found with ID: " + id);
    }
    
    public void removeBooking(String id) {
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            if (booking.getBookingID().equals(id)) {
                bookings.remove(i);
                System.out.println("Booking removed: " + id);
                return;
            }
        }
        System.out.println("Booking not found with ID: " + id);
    }
    
    public Booking searchBooking(String field, String value) {
        for (Booking booking : bookings) {
            switch (field.toLowerCase()) {
                case "id":
                    if (booking.getBookingID().equalsIgnoreCase(value)) return booking;
                    break;
                case "customerid":
                    if (booking.getCustomer().getCustomerID().equalsIgnoreCase(value)) return booking;
                    break;
                case "customer":
                    if (booking.getCustomer().getName().toLowerCase().contains(value.toLowerCase())) return booking;
                    break;
                default:
                    System.out.println("Invalid search field for booking");
            }
        }
        System.out.println("Booking not found with " + field + " = " + value);
        return null;
    }
    
    public void listAllBookings() {
        System.out.println("\n=== ALL BOOKINGS ===");
        if (bookings.isEmpty()) {
            System.out.println("No bookings made.");
            return;
        }
        for (int i = 0; i < bookings.size(); i++) {
            Booking booking = bookings.get(i);
            System.out.println((i + 1) + ". ID: " + booking.getBookingID() + 
                             ", Customer: " + booking.getCustomer().getName() + 
                             ", Date: " + booking.getDate());
        }
    }
    
    // Optional: toString method
    @Override
    public String toString() {
        return "Admin{" +
                "adminID='" + adminID + '\'' +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", travelPackages=" + travelPackages.size() +
                ", customers=" + customers.size() +
                ", bookings=" + bookings.size() +
                '}';
    }
    
    // Optional: Display admin info
    public void displayAdminInfo() {
        System.out.println("\n=== ADMIN INFORMATION ===");
        System.out.println("Admin ID: " + adminID);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Managed Packages: " + travelPackages.size());
        System.out.println("Managed Customers: " + customers.size());
        System.out.println("Managed Bookings: " + bookings.size());
    }
}