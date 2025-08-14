package Projects;

import java.util.*;
import java.time.LocalDateTime;

public class NotificationSystem {
    private List<Notification> notifications;
    private List<Issue> issues;
    private Map<User, List<Notification>> userNotifications;
    
    public NotificationSystem() {
        this.notifications = new ArrayList<>();
        this.issues = new ArrayList<>();
        this.userNotifications = new HashMap<>();
    }
    
    public void sendNotification(User user, String message, NotificationType type) {
        Notification notification = new Notification(user, message, type);
        notifications.add(notification);
        
        userNotifications.computeIfAbsent(user, k -> new ArrayList<>()).add(notification);
        
        System.out.println("Notification sent to " + user.getName() + ": " + message);
    }
    
    public void sendBulkNotification(List<User> users, String message, NotificationType type) {
        for (User user : users) {
            sendNotification(user, message, type);
        }
    }
    
    public void reportIssue(Issue issue) {
        issues.add(issue);
        
        // Send notification to staff members
        String alertMessage = "New issue reported: " + issue.getIssueType().getDisplayName() + 
                           " at " + issue.getLocation() + " - " + issue.getDescription();
        
        // In a real system, you would get staff members from UserManager
        System.out.println("ALERT: " + alertMessage);
        
        if (issue.isUrgent()) {
            System.out.println("URGENT ISSUE - Immediate attention required!");
        }
    }
    
    public void sendOverflowAlert(Bin bin) {
        String message = "Bin " + bin.getId() + " at " + bin.getLocation() + " is overflowing!";
        
        // Send to all staff members
        System.out.println("OVERFLOW ALERT: " + message);
    }
    
    public void sendCollectionReminder(User user, CollectionSchedule schedule) {
        String message = "Reminder: Waste collection scheduled for " + schedule.getDate() + 
                        " at " + schedule.getTimeSlot() + " in your area.";
        
        sendNotification(user, message, NotificationType.COLLECTION_REMINDER);
    }
    
    public void sendServiceDisruption(User user, String reason, String estimatedTime) {
        String message = "Service Disruption: " + reason + ". Estimated resolution time: " + estimatedTime;
        
        sendNotification(user, message, NotificationType.SERVICE_DISRUPTION);
    }
    
    public void sendFeedbackRequest(User user, String serviceType) {
        String message = "Please provide feedback for your recent " + serviceType + " service.";
        
        sendNotification(user, message, NotificationType.FEEDBACK_REQUEST);
    }
    
    public void displayNotifications(User user) {
        List<Notification> userNotifs = userNotifications.get(user);
        
        if (userNotifs == null || userNotifs.isEmpty()) {
            System.out.println("No notifications for " + user.getName());
            return;
        }
        
        System.out.println("\n=== NOTIFICATIONS FOR " + user.getName().toUpperCase() + " ===");
        for (Notification notification : userNotifs) {
            System.out.printf("[%s] %s: %s%n", 
                           notification.getType(), 
                           notification.getTimestamp(), 
                           notification.getMessage());
        }
    }
    
    public void displayAllIssues() {
        System.out.println("\n=== ALL REPORTED ISSUES ===");
        if (issues.isEmpty()) {
            System.out.println("No issues reported.");
            return;
        }
        
        for (Issue issue : issues) {
            System.out.printf("ID: %s, Type: %s, Location: %s, Status: %s, Priority: %d%n", 
                           issue.getId(), issue.getIssueType(), issue.getLocation(), 
                           issue.getStatus(), issue.getPriority());
            System.out.println("Description: " + issue.getDescription());
            System.out.println("Reported by: " + issue.getReporter().getName());
            System.out.println("Report time: " + issue.getReportTime());
            System.out.println("---");
        }
    }
    
    public List<Issue> getUrgentIssues() {
        List<Issue> urgentIssues = new ArrayList<>();
        for (Issue issue : issues) {
            if (issue.isUrgent() && !issue.isResolved()) {
                urgentIssues.add(issue);
            }
        }
        return urgentIssues;
    }
    
    public List<Issue> getIssuesByStatus(String status) {
        List<Issue> filteredIssues = new ArrayList<>();
        for (Issue issue : issues) {
            if (issue.getStatus().equals(status)) {
                filteredIssues.add(issue);
            }
        }
        return filteredIssues;
    }
    
    public void assignIssue(Issue issue, String staffMember) {
        issue.assignTo(staffMember);
        System.out.println("Issue " + issue.getId() + " assigned to " + staffMember);
    }
    
    public void resolveIssue(Issue issue, String resolutionNotes) {
        issue.resolve(resolutionNotes);
        System.out.println("Issue " + issue.getId() + " resolved successfully.");
    }
    
    public void clearNotifications(User user) {
        userNotifications.remove(user);
        System.out.println("Notifications cleared for " + user.getName());
    }
} 