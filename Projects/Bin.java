package Projects;

import java.time.LocalDateTime;

public class Bin {
    private String id;
    private String location;
    private double capacity;
    private double currentLevel;
    private WasteType wasteType;
    private boolean isActive;
    private LocalDateTime lastMaintenance;
    private LocalDateTime lastCollection;
    private String status;
    private double latitude;
    private double longitude;
    
    public Bin(String location, double capacity, WasteType wasteType, double latitude, double longitude) {
        this.id = generateBinId();
        this.location = location;
        this.capacity = capacity;
        this.currentLevel = 0.0;
        this.wasteType = wasteType;
        this.isActive = true;
        this.lastMaintenance = LocalDateTime.now();
        this.lastCollection = LocalDateTime.now();
        this.status = "Active";
        this.latitude = latitude;
        this.longitude = longitude;
    }
    
    private String generateBinId() {
        return "BIN_" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public double getCapacity() { return capacity; }
    public void setCapacity(double capacity) { this.capacity = capacity; }
    public double getCurrentLevel() { return currentLevel; }
    public void setCurrentLevel(double currentLevel) { 
        this.currentLevel = Math.min(currentLevel, capacity);
        updateStatus();
    }
    public WasteType getWasteType() { return wasteType; }
    public void setWasteType(WasteType wasteType) { this.wasteType = wasteType; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public LocalDateTime getLastMaintenance() { return lastMaintenance; }
    public void setLastMaintenance(LocalDateTime lastMaintenance) { this.lastMaintenance = lastMaintenance; }
    public LocalDateTime getLastCollection() { return lastCollection; }
    public void setLastCollection(LocalDateTime lastCollection) { this.lastCollection = lastCollection; }
    public String getStatus() { return status; }
    public double getLatitude() { return latitude; }
    public double getLongitude() { return longitude; }
    
    public double getFillPercentage() {
        return (currentLevel / capacity) * 100;
    }
    
    public boolean isOverflowing() {
        return getFillPercentage() >= 90;
    }
    
    public boolean needsMaintenance() {
        return LocalDateTime.now().minusDays(30).isAfter(lastMaintenance);
    }
    
    public boolean needsCollection() {
        return getFillPercentage() >= 80 || 
               LocalDateTime.now().minusDays(7).isAfter(lastCollection);
    }
    
    private void updateStatus() {
        if (getFillPercentage() >= 90) {
            status = "Overflowing";
        } else if (getFillPercentage() >= 80) {
            status = "High Level";
        } else if (getFillPercentage() >= 50) {
            status = "Medium Level";
        } else {
            status = "Low Level";
        }
    }
    
    public void addWaste(double amount) {
        setCurrentLevel(currentLevel + amount);
    }
    
    public void emptyBin() {
        currentLevel = 0.0;
        lastCollection = LocalDateTime.now();
        updateStatus();
    }
    
    public void performMaintenance() {
        lastMaintenance = LocalDateTime.now();
        status = "Maintained";
    }
    
    @Override
    public String toString() {
        return String.format("Bin{id='%s', location='%s', wasteType=%s, fillLevel=%.1f%%, status='%s'}", 
                           id, location, wasteType, getFillPercentage(), status);
    }
} 
