package Projects;

public enum WasteType {
    ORGANIC("Organic Waste", "Green"),
    RECYCLABLE("Recyclable Waste", "Blue"),
    HAZARDOUS("Hazardous Waste", "Red"),
    GENERAL("General Waste", "Black"),
    ELECTRONIC("Electronic Waste", "Yellow"),
    MEDICAL("Medical Waste", "Orange");
    
    private final String displayName;
    private final String colorCode;
    
    WasteType(String displayName, String colorCode) {
        this.displayName = displayName;
        this.colorCode = colorCode;
    }
    
    public String getDisplayName() {
        return displayName;
    }
    
    public String getColorCode() {
        return colorCode;
    }
    
    @Override
    public String toString() {
        return displayName;
    }
} 