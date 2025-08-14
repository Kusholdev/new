package Projects;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class CollectionSchedule {
    private String id;
    private CollectionRoute route;
    private LocalDate date;
    private String timeSlot;
    private String status;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String notes;
    
    public CollectionSchedule(CollectionRoute route, LocalDate date, String timeSlot) {
        this.id = generateScheduleId();
        this.route = route;
        this.date = date;
        this.timeSlot = timeSlot;
        this.status = "Pending";
        this.startTime = null;
        this.endTime = null;
        this.notes = "";
    }
    
    private String generateScheduleId() {
        return "SCHEDULE_" + System.currentTimeMillis();
    }
    
    public void startCollection() {
        this.status = "In Progress";
        this.startTime = LocalDateTime.now();
    }
    
    public void markComplete() {
        this.status = "Completed";
        this.endTime = LocalDateTime.now();
    }
    
    public void cancel() {
        this.status = "Cancelled";
    }
    
    public double getDuration() {
        if (startTime != null && endTime != null) {
            return java.time.Duration.between(startTime, endTime).toMinutes();
        }
        return 0.0;
    }
    
    public boolean isOverdue() {
        return date.isBefore(LocalDate.now()) && "Pending".equals(status);
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public CollectionRoute getRoute() { return route; }
    public void setRoute(CollectionRoute route) { this.route = route; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    @Override
    public String toString() {
        return String.format("CollectionSchedule{id='%s', route='%s', date=%s, timeSlot='%s', status='%s'}", 
                           id, route.getName(), date, timeSlot, status);
    }
} 