package travel;

public class Room {
         // Core attributes
    private String roomId;
    private String type;
    private boolean seaView;
    private double price;
    private boolean available;
    
    public Room(String roomId, String type, boolean seaView, double price) {
        this.roomId = roomId;
        this.type = type;
        this.seaView = seaView;
        this.price = price;
        this.available = true;
    }
    
    // Simple getters
    public String getRoomId() { return roomId; }
    public String getType() { return type; }
    public boolean isSeaView() { return seaView; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    
    // Simple setters
    public void setRoomId(String id) { this.roomId = id; }
    public void setType(String type) { this.type = type; }
    public void setSeaView(boolean seaView) { this.seaView = seaView; }
    public void setPrice(double price) { this.price = price; }
    public void setAvailable(boolean available) { this.available = available; }
    
    // Simple methods
    public void bookRoom() {
        if (available) {
            available = false;
           System.out.println("Room " + roomId + " booked!");
        }
    }
    
    public void freeRoom() {
        available = true;
        System.out.println("Room " + roomId + " is now available!");
    }
}