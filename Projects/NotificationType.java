package Projects;

public enum NotificationType {
    COLLECTION_REMINDER("Collection Reminder"),
    OVERFLOW_ALERT("Overflow Alert"),
    SERVICE_DISRUPTION("Service Disruption"),
    EMERGENCY_ALERT("Emergency Alert"),
    FEEDBACK_REQUEST("Feedback Request"),
    MAINTENANCE_ALERT("Maintenance Alert"),
    REWARD_POINTS("Reward Points"),
    GENERAL("General Notification");
    
    private final String displayName;
    
    NotificationType(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
} 
