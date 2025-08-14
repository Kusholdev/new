package Projects;

import java.time.LocalDateTime;

public class Issue {
    private String id;
    private User reporter;
    private IssueType issueType;
    private String description;
    private String location;
    private LocalDateTime reportTime;
    private String status;
    private String assignedTo;
    private LocalDateTime resolvedTime;
    private String resolutionNotes;
    private int priority;
    
    public Issue(User reporter, IssueType issueType, String description, String location) {
        this.id = generateIssueId();
        this.reporter = reporter;
        this.issueType = issueType;
        this.description = description;
        this.location = location;
        this.reportTime = LocalDateTime.now();
        this.status = "Open";
        this.priority = calculatePriority();
    }
    
    private String generateIssueId() {
        return "ISSUE_" + System.currentTimeMillis();
    }
    
    private int calculatePriority() {
        switch (issueType) {
            case HAZARDOUS_WASTE:
                return 1; // Highest priority
            case BIN_OVERFLOW:
                return 2;
            case BIN_DAMAGE:
                return 3;
            case MISSED_COLLECTION:
                return 4;
            case OTHER:
                return 5; // Lowest priority
            default:
                return 3;
        }
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public User getReporter() { return reporter; }
    public IssueType getIssueType() { return issueType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDateTime getReportTime() { return reportTime; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public LocalDateTime getResolvedTime() { return resolvedTime; }
    public void setResolvedTime(LocalDateTime resolvedTime) { this.resolvedTime = resolvedTime; }
    public String getResolutionNotes() { return resolutionNotes; }
    public void setResolutionNotes(String resolutionNotes) { this.resolutionNotes = resolutionNotes; }
    public int getPriority() { return priority; }
    public void setPriority(int priority) { this.priority = priority; }
    
    public void assignTo(String staffMember) {
        this.assignedTo = staffMember;
        this.status = "Assigned";
    }
    
    public void resolve(String resolutionNotes) {
        this.status = "Resolved";
        this.resolvedTime = LocalDateTime.now();
        this.resolutionNotes = resolutionNotes;
    }
    
    public boolean isUrgent() {
        return priority <= 2;
    }
    
    public boolean isResolved() {
        return "Resolved".equals(status);
    }
    
    @Override
    public String toString() {
        return String.format("Issue{id='%s', type=%s, status='%s', priority=%d, location='%s'}", 
                           id, issueType, status, priority, location);
    }
} 