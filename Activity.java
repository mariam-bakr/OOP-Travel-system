package travel;


public class Activity {
   
     private String activityId;
    private String name;
    private String description;
    private String schedule;
    private double price;
    
    public Activity(String activityId, String name, String description, String schedule, double price) {
        this.activityId = activityId;
        this.name = name;
        this.description = description;
        this.schedule = schedule;
        this.price = price;
    }
    
    // Simple getters
    public String getActivityId() { return activityId; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getSchedule() { return schedule; }
    public double getPrice() { return price; }
    
    // Simple display
    public void showActivity() {
        System.out.println(name + " - $" + price);
        System.out.println("When: " + schedule);
        System.out.println(description);
    }

}