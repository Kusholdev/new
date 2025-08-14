package Projects;

import java.time.LocalDateTime;

public class Notification {
    private String id;
    private User recipient;
    private String message;
    private NotificationType type;
    private LocalDateTime timestamp;
    private boolean isRead;
    
    public Notification(User recipient, String message, NotificationType type) {
        this.id = generateNotificationId();
        this.recipient = recipient;
        this.message = message;
        this.type = type;
        this.timestamp = LocalDateTime.now();
        this.isRead = false;
    }
    
    private String generateNotificationId() {
        return "NOTIF_" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public User getRecipient() { return recipient; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public NotificationType getType() { return type; }
    public void setType(NotificationType type) { this.type = type; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }
    
    public void markAsRead() {
        this.isRead = true;
    }
    
    public boolean isUrgent() {
        return type == NotificationType.EMERGENCY_ALERT || 
               type == NotificationType.OVERFLOW_ALERT;
    }
    
    @Override
    public String toString() {
        return String.format("Notification{id='%s', type=%s, message='%s', read=%s}", 
                           id, type, message, isRead);
    }
} 
