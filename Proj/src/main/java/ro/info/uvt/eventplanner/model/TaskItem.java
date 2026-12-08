package ro.info.uvt.eventplanner.model;

import jakarta.persistence.*;

@Entity
public class TaskItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String note;
    private String photoUrl;
    private double cost;
    private int prepTimeMinutes;

    public TaskItem() {}

    public TaskItem(String name, String note, String photoUrl, double cost, int prepTimeMinutes) {
        this.name = name;
        this.note = note;
        this.photoUrl = photoUrl;
        this.cost = cost;
        this.prepTimeMinutes = prepTimeMinutes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    public int getPrepTimeMinutes() { return prepTimeMinutes; }
    public void setPrepTimeMinutes(int prepTimeMinutes) { this.prepTimeMinutes = prepTimeMinutes; }
}