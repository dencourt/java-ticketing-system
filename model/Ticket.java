package model;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Ticket {
    private String id;
    private String title;
    private String category;
    private String priority;
    private String description;
    private LocalDateTime dateCreated;
    private String createdBy;
    private String status;
    private ArrayList<TicketHistory> ticketHistory;

    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    public Ticket(String id, String title, String category, String priority, String description, LocalDateTime dateCreated, String createdBy, String status) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.description = description;
        this.dateCreated = dateCreated;
        this.createdBy = createdBy;
        this.status = status;
        this.ticketHistory = new ArrayList<>();
    }

    public String toString() {
        return "Ticket ID: " + id + "\nTitle: " + title + "\nCategory: " + category + "\nPriority: " + priority + "\nDescription: " + description + "\nDate Created: " + dateCreated.format(dateFormat) + "\nCreated By: " + createdBy + "\nStatus: " + status + "\n";
    }

    public String getID() {
        return id;
    }

    public void setID(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getDateCreated() {
        return dateCreated;
    }

    public void setDateCreated(LocalDateTime dateCreated) {
        this.dateCreated = dateCreated;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(String createdBy) {
        this.createdBy = createdBy;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<TicketHistory> getTicketHistory() {
        return ticketHistory;
    }

    public void setTicketHistory(ArrayList<TicketHistory> ticketHistory) {
        this.ticketHistory = ticketHistory;
    }
}


