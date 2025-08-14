package Projects;

import java.util.*;
import java.util.Scanner;
import java.time.LocalDateTime;

public class BinManager {
    private Map<String, Bin> bins;
    private int overflowThreshold;
    
    public BinManager() {
        this.bins = new HashMap<>();
        this.overflowThreshold = 90; // Default 90% threshold
    }
    
    public void initializeSampleData() {
        // Create sample bins
        Bin bin1 = new Bin("Downtown Main Street", 1000.0, WasteType.GENERAL, 40.7128, -74.0060);
        Bin bin2 = new Bin("Central Park East", 800.0, WasteType.ORGANIC, 40.7589, -73.9851);
        Bin bin3 = new Bin("Recycling Center", 1200.0, WasteType.RECYCLABLE, 40.7505, -73.9934);
        Bin bin4 = new Bin("Hospital Area", 600.0, WasteType.MEDICAL, 40.7614, -73.9776);
        Bin bin5 = new Bin("Industrial Zone", 1500.0, WasteType.HAZARDOUS, 40.7182, -73.9584);
        
        // Add some waste to bins
        bin1.addWaste(750.0);
        bin2.addWaste(720.0); // Overflowing
        bin3.addWaste(400.0);
        bin4.addWaste(300.0);
        bin5.addWaste(1200.0); // High level
        
        addBin(bin1);
        addBin(bin2);
        addBin(bin3);
        addBin(bin4);
        addBin(bin5);
    }
    
    public void addBin(Bin bin) {
        bins.put(bin.getId(), bin);
    }
    
    public Bin getBin(String binId) {
        return bins.get(binId);
    }
    
    public List<Bin> getAllBins() {
        return new ArrayList<>(bins.values());
    }
    
    public List<Bin> getBinsByType(WasteType wasteType) {
        List<Bin> filteredBins = new ArrayList<>();
        for (Bin bin : bins.values()) {
            if (bin.getWasteType() == wasteType) {
                filteredBins.add(bin);
            }
        }
        return filteredBins;
    }
    
    public List<Bin> getOverflowingBins() {
        List<Bin> overflowingBins = new ArrayList<>();
        for (Bin bin : bins.values()) {
            if (bin.isOverflowing()) {
                overflowingBins.add(bin);
            }
        }
        return overflowingBins;
    }
    
    public List<Bin> getBinsNeedingMaintenance() {
        List<Bin> maintenanceBins = new ArrayList<>();
        for (Bin bin : bins.values()) {
            if (bin.needsMaintenance()) {
                maintenanceBins.add(bin);
            }
        }
        return maintenanceBins;
    }
    
    public List<Bin> getBinsNeedingCollection() {
        List<Bin> collectionBins = new ArrayList<>();
        for (Bin bin : bins.values()) {
            if (bin.needsCollection()) {
                collectionBins.add(bin);
            }
        }
        return collectionBins;
    }
    
    public void updateBinLevel(String binId, double newLevel) {
        Bin bin = bins.get(binId);
        if (bin != null) {
            bin.setCurrentLevel(newLevel);
            if (bin.isOverflowing()) {
                System.out.println("ALERT: Bin " + binId + " is overflowing!");
            }
        }
    }
    
    public void emptyBin(String binId) {
        Bin bin = bins.get(binId);
        if (bin != null) {
            bin.emptyBin();
            System.out.println("Bin " + binId + " has been emptied.");
        }
    }
    
    public void performMaintenance(String binId) {
        Bin bin = bins.get(binId);
        if (bin != null) {
            bin.performMaintenance();
            System.out.println("Maintenance performed on bin " + binId);
        }
    }
    
    public void setOverflowThreshold(int threshold) {
        this.overflowThreshold = threshold;
    }
    
    public void displayBins() {
        System.out.println("\n=== WASTE BINS ===");
        for (Bin bin : bins.values()) {
            System.out.printf("ID: %s, Location: %s, Type: %s, Fill Level: %.1f%%, Status: %s%n", 
                           bin.getId(), bin.getLocation(), bin.getWasteType(), 
                           bin.getFillPercentage(), bin.getStatus());
        }
    }
    
    public void manageBins(Scanner scanner) {
        while (true) {
            System.out.println("\n=== BIN MANAGEMENT ===");
            System.out.println("1. View All Bins");
            System.out.println("2. View Bins by Type");
            System.out.println("3. View Overflowing Bins");
            System.out.println("4. View Bins Needing Maintenance");
            System.out.println("5. Add New Bin");
            System.out.println("6. Update Bin Level");
            System.out.println("7. Empty Bin");
            System.out.println("8. Perform Maintenance");
            System.out.println("9. Back to Admin Panel");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    displayBins();
                    break;
                case 2:
                    displayBinsByType(scanner);
                    break;
                case 3:
                    displayOverflowingBins();
                    break;
                case 4:
                    displayBinsNeedingMaintenance();
                    break;
                case 5:
                    addNewBin(scanner);
                    break;
                case 6:
                    updateBinLevel(scanner);
                    break;
                case 7:
                    emptyBin(scanner);
                    break;
                case 8:
                    performMaintenance(scanner);
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void displayBinsByType(Scanner scanner) {
        System.out.println("Select waste type:");
        System.out.println("1. General Waste");
        System.out.println("2. Organic Waste");
        System.out.println("3. Recyclable Waste");
        System.out.println("4. Hazardous Waste");
        System.out.println("5. Medical Waste");
        System.out.println("6. Electronic Waste");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        WasteType wasteType;
        switch (choice) {
            case 1: wasteType = WasteType.GENERAL; break;
            case 2: wasteType = WasteType.ORGANIC; break;
            case 3: wasteType = WasteType.RECYCLABLE; break;
            case 4: wasteType = WasteType.HAZARDOUS; break;
            case 5: wasteType = WasteType.MEDICAL; break;
            case 6: wasteType = WasteType.ELECTRONIC; break;
            default: wasteType = WasteType.GENERAL;
        }
        
        List<Bin> filteredBins = getBinsByType(wasteType);
        System.out.println("\n=== " + wasteType.getDisplayName().toUpperCase() + " BINS ===");
        for (Bin bin : filteredBins) {
            System.out.printf("ID: %s, Location: %s, Fill Level: %.1f%%, Status: %s%n", 
                           bin.getId(), bin.getLocation(), bin.getFillPercentage(), bin.getStatus());
        }
    }
    
    private void displayOverflowingBins() {
        List<Bin> overflowingBins = getOverflowingBins();
        System.out.println("\n=== OVERFLOWING BINS ===");
        if (overflowingBins.isEmpty()) {
            System.out.println("No bins are currently overflowing.");
        } else {
            for (Bin bin : overflowingBins) {
                System.out.printf("ID: %s, Location: %s, Fill Level: %.1f%%%n", 
                               bin.getId(), bin.getLocation(), bin.getFillPercentage());
            }
        }
    }
    
    private void displayBinsNeedingMaintenance() {
        List<Bin> maintenanceBins = getBinsNeedingMaintenance();
        System.out.println("\n=== BINS NEEDING MAINTENANCE ===");
        if (maintenanceBins.isEmpty()) {
            System.out.println("No bins need maintenance.");
        } else {
            for (Bin bin : maintenanceBins) {
                System.out.printf("ID: %s, Location: %s, Last Maintenance: %s%n", 
                               bin.getId(), bin.getLocation(), bin.getLastMaintenance());
            }
        }
    }
    
    private void addNewBin(Scanner scanner) {
        System.out.print("Enter bin location: ");
        String location = scanner.nextLine();
        
        System.out.print("Enter bin capacity (kg): ");
        double capacity = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        System.out.println("Select waste type:");
        System.out.println("1. General Waste");
        System.out.println("2. Organic Waste");
        System.out.println("3. Recyclable Waste");
        System.out.println("4. Hazardous Waste");
        System.out.println("5. Medical Waste");
        System.out.println("6. Electronic Waste");
        
        int wasteTypeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        WasteType wasteType;
        switch (wasteTypeChoice) {
            case 1: wasteType = WasteType.GENERAL; break;
            case 2: wasteType = WasteType.ORGANIC; break;
            case 3: wasteType = WasteType.RECYCLABLE; break;
            case 4: wasteType = WasteType.HAZARDOUS; break;
            case 5: wasteType = WasteType.MEDICAL; break;
            case 6: wasteType = WasteType.ELECTRONIC; break;
            default: wasteType = WasteType.GENERAL;
        }
        
        System.out.print("Enter latitude: ");
        double latitude = scanner.nextDouble();
        System.out.print("Enter longitude: ");
        double longitude = scanner.nextDouble();
        scanner.nextLine(); // Consume newline
        
        Bin newBin = new Bin(location, capacity, wasteType, latitude, longitude);
        addBin(newBin);
        System.out.println("New bin added successfully: " + newBin.getId());
    }
    
    private void updateBinLevel(Scanner scanner) {
        System.out.print("Enter bin ID: ");
        String binId = scanner.nextLine();
        
        Bin bin = getBin(binId);
        if (bin != null) {
            System.out.printf("Current level: %.1f kg (%.1f%%)%n", 
                           bin.getCurrentLevel(), bin.getFillPercentage());
            System.out.print("Enter new level (kg): ");
            double newLevel = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            
            updateBinLevel(binId, newLevel);
        } else {
            System.out.println("Bin not found.");
        }
    }
    
    private void emptyBin(Scanner scanner) {
        System.out.print("Enter bin ID to empty: ");
        String binId = scanner.nextLine();
        emptyBin(binId);
    }
    
    private void performMaintenance(Scanner scanner) {
        System.out.print("Enter bin ID for maintenance: ");
        String binId = scanner.nextLine();
        performMaintenance(binId);
    }
} 
