 package Projects;

 
 public enum UserType {
    RESIDENT("Resident"),
    STAFF("Staff"),
    ADMIN("Administrator");
    
    private final String displayName;
    
    UserType(String displayName) {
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