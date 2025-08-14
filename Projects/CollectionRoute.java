package Projects;

import java.util.*;

public class CollectionRoute {
    private String id;
    private String name;
    private StaffMember staff;
    private String area;
    private List<Bin> bins;
    private double estimatedDuration;
    private double totalDistance;
    
    public CollectionRoute(String name, StaffMember staff, String area) {
        this.id = generateRouteId();
        this.name = name;
        this.staff = staff;
        this.area = area;
        this.bins = new ArrayList<>();
        this.estimatedDuration = 0.0;
        this.totalDistance = 0.0;
    }
    
    private String generateRouteId() {
        return "ROUTE_" + System.currentTimeMillis();
    }
    
    public void addBin(Bin bin) {
        bins.add(bin);
        calculateRouteMetrics();
    }
    
    public void removeBin(Bin bin) {
        bins.remove(bin);
        calculateRouteMetrics();
    }
    
    private void calculateRouteMetrics() {
        // Simple calculation: 10 minutes per bin + 5 minutes travel time
        this.estimatedDuration = bins.size() * 10.0 + (bins.size() - 1) * 5.0;
        
        // Simple distance calculation: 2 km per bin
        this.totalDistance = bins.size() * 2.0;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public StaffMember getStaff() { return staff; }
    public void setStaff(StaffMember staff) { this.staff = staff; }
    public String getArea() { return area; }
    public void setArea(String area) { this.area = area; }
    public List<Bin> getBins() { return bins; }
    public double getEstimatedDuration() { return estimatedDuration; }
    public double getTotalDistance() { return totalDistance; }
    
    public int getBinCount() {
        return bins.size();
    }
    
    public boolean isEmpty() {
        return bins.isEmpty();
    }
    
    @Override
    public String toString() {
        return String.format("CollectionRoute{id='%s', name='%s', staff='%s', area='%s', bins=%d}", 
                           id, name, staff.getName(), area, bins.size());
    }
} 
