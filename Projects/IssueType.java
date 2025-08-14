package Projects;
public enum IssueType {
    BIN_OVERFLOW("Bin Overflow"),
    BIN_DAMAGE("Bin Damage"),
    MISSED_COLLECTION("Missed Collection"),
    HAZARDOUS_WASTE("Hazardous Waste Report"),
    OTHER("Other Issue");
    
    private final String displayName;
    
    IssueType(String displayName) {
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