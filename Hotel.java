package travel;
import java.util.*;


public class Hotel {
    
        // Attributes from UML
    private String hotelID;
    private String name;
    private int rank; // 1-5 stars
    private ArrayList<Room> rooms;
    
    public Hotel(String hotelID, String name, int rank) {
        this.hotelID = hotelID;
        this.name = name;
        this.rank = rank;
        this.rooms = new ArrayList<>();
    }
    
    // Simple getters
    public String getHotelID() { return hotelID; }
    public String getName() { return name; }
    public int getRank() { return rank; }
    public ArrayList<Room> getRooms() { return rooms; }
    
    // Simple setters
    public void setHotelID(String id) { this.hotelID = id; }
    public void setName(String name) { this.name = name; }
    public void setRank(int rank) { this.rank = rank; }
    public void setRooms(ArrayList<Room> rooms) { this.rooms = rooms; }
    
    // Simple methods from UML
    public void addRoom(Room room) {
        rooms.add(room);
        System.out.println("Room added to " + name);
    }
    
    public boolean removeRoom(String roomId) {
        for (Room room : rooms) {
            if (room.getRoomId().equals(roomId)) {
                rooms.remove(room);
                System.out.println("Room removed from " + name);
                return true;
            }
        }
        return false;
    }
    
    public void listRooms() {
        System.out.println("Rooms in " + name + ":");
        for (Room room : rooms) {
            String available = room.isAvailable() ? "Available" : "Booked";
            System.out.println("- " + room.getType() + " ($" + room.getPrice() + ") - " + available);
        }
    }

}