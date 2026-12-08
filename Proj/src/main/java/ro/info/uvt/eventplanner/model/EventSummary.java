package ro.info.uvt.eventplanner.model;

public class EventSummary {
    private String eventName;
    private int totalCategories;
    private int totalTasks;
    private double totalCost;
    private int totalPrepTimeMinutes;

    public EventSummary(String eventName, int totalCategories, int totalTasks, double totalCost, int totalPrepTimeMinutes) {
        this.eventName = eventName;
        this.totalCategories = totalCategories;
        this.totalTasks = totalTasks;
        this.totalCost = totalCost;
        this.totalPrepTimeMinutes = totalPrepTimeMinutes;
    }

    public String getEventName() { return eventName; }
    public int getTotalCategories() { return totalCategories; }
    public int getTotalTasks() { return totalTasks; }
    public double getTotalCost() { return totalCost; }
    public int getTotalPrepTimeMinutes() { return totalPrepTimeMinutes; }
}