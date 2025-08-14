package Projects;

import java.util.*;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.LocalDate;

public class CollectionManager {
    private List<CollectionRoute> routes;
    private List<CollectionSchedule> schedules;
    private BinManager binManager;
    private Map<String, StaffMember> staffMembers;
    
    public CollectionManager() {
        this.routes = new ArrayList<>();
        this.schedules = new ArrayList<>();
        this.binManager = new BinManager();
        this.staffMembers = new HashMap<>();
    }
    
    public void initializeSampleData() {
        // Initialize sample staff members
        StaffMember staff1 = new StaffMember("John Driver", "driver1", "driver123", "john.driver@wms.com", "1234567890", "Driver");
        StaffMember staff2 = new StaffMember("Jane Driver", "driver2", "driver123", "jane.driver@wms.com", "1234567891", "Driver");
        StaffMember supervisor = new StaffMember("Mike Supervisor", "supervisor", "super123", "mike.super@wms.com", "1234567892", "Supervisor");
        
        staffMembers.put(staff1.getUsername(), staff1);
        staffMembers.put(staff2.getUsername(), staff2);
        staffMembers.put(supervisor.getUsername(), supervisor);
        
        // Initialize sample routes
        CollectionRoute route1 = new CollectionRoute("Route A", staff1, "Downtown Area");
        CollectionRoute route2 = new CollectionRoute("Route B", staff2, "Suburban Area");
        
        routes.add(route1);
        routes.add(route2);
        
        // Initialize sample schedules
        CollectionSchedule schedule1 = new CollectionSchedule(route1, LocalDate.now().plusDays(1), "Morning");
        CollectionSchedule schedule2 = new CollectionSchedule(route2, LocalDate.now().plusDays(2), "Afternoon");
        
        schedules.add(schedule1);
        schedules.add(schedule2);
    }
    
    public void showCollectionMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n=== COLLECTION MANAGEMENT ===");
            System.out.println("1. View Collection Routes");
            System.out.println("2. View Collection Schedules");
            System.out.println("3. Create New Route");
            System.out.println("4. Schedule Collection");
            System.out.println("5. Mark Collection Complete");
            System.out.println("6. View Bins Needing Collection");
            System.out.println("7. Back to Main Menu");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    displayRoutes();
                    break;
                case 2:
                    displaySchedules();
                    break;
                case 3:
                    createNewRoute(scanner);
                    break;
                case 4:
                    scheduleCollection(scanner);
                    break;
                case 5:
                    markCollectionComplete(scanner);
                    break;
                case 6:
                    displayBinsNeedingCollection();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    public void optimizeRoutes() {
        System.out.println("\n=== ROUTE OPTIMIZATION ===");
        
        List<Bin> binsNeedingCollection = binManager.getBinsNeedingCollection();
        if (binsNeedingCollection.isEmpty()) {
            System.out.println("No bins need collection at this time.");
            return;
        }
        
        System.out.println("Optimizing routes for " + binsNeedingCollection.size() + " bins...");
        
        // Simple optimization: group bins by area and assign to nearest staff
        Map<String, List<Bin>> binsByArea = new HashMap<>();
        for (Bin bin : binsNeedingCollection) {
            String area = getAreaFromLocation(bin.getLocation());
            binsByArea.computeIfAbsent(area, k -> new ArrayList<>()).add(bin);
        }
        
        List<StaffMember> availableStaff = new ArrayList<>(staffMembers.values());
        int staffIndex = 0;
        
        for (Map.Entry<String, List<Bin>> entry : binsByArea.entrySet()) {
            if (staffIndex < availableStaff.size()) {
                StaffMember staff = availableStaff.get(staffIndex);
                String routeName = "Optimized Route " + (staffIndex + 1);
                CollectionRoute route = new CollectionRoute(routeName, staff, entry.getKey());
                
                for (Bin bin : entry.getValue()) {
                    route.addBin(bin);
                }
                
                routes.add(route);
                System.out.println("Created " + routeName + " for " + staff.getName() + 
                                 " covering " + entry.getValue().size() + " bins in " + entry.getKey());
                staffIndex++;
            }
        }
        
        System.out.println("Route optimization completed!");
    }
    
    private String getAreaFromLocation(String location) {
        if (location.contains("Downtown")) return "Downtown";
        if (location.contains("Central Park")) return "Central Park";
        if (location.contains("Hospital")) return "Hospital Area";
        if (location.contains("Industrial")) return "Industrial Zone";
        return "Other";
    }
    
    private void displayRoutes() {
        System.out.println("\n=== COLLECTION ROUTES ===");
        for (CollectionRoute route : routes) {
            System.out.printf("Route: %s, Staff: %s, Area: %s, Bins: %d%n", 
                           route.getName(), route.getStaff().getName(), 
                           route.getArea(), route.getBins().size());
        }
    }
    
    private void displaySchedules() {
        System.out.println("\n=== COLLECTION SCHEDULES ===");
        for (CollectionSchedule schedule : schedules) {
            System.out.printf("Date: %s, Time: %s, Route: %s, Status: %s%n", 
                           schedule.getDate(), schedule.getTimeSlot(), 
                           schedule.getRoute().getName(), schedule.getStatus());
        }
    }
    
    private void createNewRoute(Scanner scanner) {
        System.out.print("Enter route name: ");
        String routeName = scanner.nextLine();
        
        System.out.print("Enter area: ");
        String area = scanner.nextLine();
        
        System.out.println("Select staff member:");
        int index = 1;
        for (StaffMember staff : staffMembers.values()) {
            System.out.println(index + ". " + staff.getName() + " (" + staff.getRole() + ")");
            index++;
        }
        
        int staffChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (staffChoice > 0 && staffChoice <= staffMembers.size()) {
            StaffMember selectedStaff = new ArrayList<>(staffMembers.values()).get(staffChoice - 1);
            CollectionRoute newRoute = new CollectionRoute(routeName, selectedStaff, area);
            routes.add(newRoute);
            System.out.println("New route created successfully!");
        } else {
            System.out.println("Invalid staff selection.");
        }
    }
    
    private void scheduleCollection(Scanner scanner) {
        if (routes.isEmpty()) {
            System.out.println("No routes available. Please create a route first.");
            return;
        }
        
        System.out.println("Select route:");
        for (int i = 0; i < routes.size(); i++) {
            CollectionRoute route = routes.get(i);
            System.out.println((i + 1) + ". " + route.getName() + " (" + route.getStaff().getName() + ")");
        }
        
        int routeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (routeChoice > 0 && routeChoice <= routes.size()) {
            CollectionRoute selectedRoute = routes.get(routeChoice - 1);
            
            System.out.print("Enter collection date (YYYY-MM-DD): ");
            String dateStr = scanner.nextLine();
            LocalDate date = LocalDate.parse(dateStr);
            
            System.out.println("Select time slot:");
            System.out.println("1. Morning (6:00 AM - 12:00 PM)");
            System.out.println("2. Afternoon (12:00 PM - 6:00 PM)");
            System.out.println("3. Evening (6:00 PM - 12:00 AM)");
            
            int timeChoice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            String timeSlot;
            switch (timeChoice) {
                case 1: timeSlot = "Morning"; break;
                case 2: timeSlot = "Afternoon"; break;
                case 3: timeSlot = "Evening"; break;
                default: timeSlot = "Morning";
            }
            
            CollectionSchedule schedule = new CollectionSchedule(selectedRoute, date, timeSlot);
            schedules.add(schedule);
            System.out.println("Collection scheduled successfully!");
        } else {
            System.out.println("Invalid route selection.");
        }
    }
    
    private void markCollectionComplete(Scanner scanner) {
        System.out.println("Select schedule to mark complete:");
        List<CollectionSchedule> pendingSchedules = new ArrayList<>();
        int index = 1;
        
        for (CollectionSchedule schedule : schedules) {
            if ("Pending".equals(schedule.getStatus())) {
                System.out.println(index + ". " + schedule.getRoute().getName() + 
                                 " - " + schedule.getDate() + " " + schedule.getTimeSlot());
                pendingSchedules.add(schedule);
                index++;
            }
        }
        
        if (pendingSchedules.isEmpty()) {
            System.out.println("No pending collections.");
            return;
        }
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        if (choice > 0 && choice <= pendingSchedules.size()) {
            CollectionSchedule schedule = pendingSchedules.get(choice - 1);
            schedule.markComplete();
            
            // Empty all bins in the route
            for (Bin bin : schedule.getRoute().getBins()) {
                bin.emptyBin();
            }
            
            System.out.println("Collection marked as complete!");
        } else {
            System.out.println("Invalid selection.");
        }
    }
    
    private void displayBinsNeedingCollection() {
        List<Bin> binsNeedingCollection = binManager.getBinsNeedingCollection();
        System.out.println("\n=== BINS NEEDING COLLECTION ===");
        if (binsNeedingCollection.isEmpty()) {
            System.out.println("No bins need collection at this time.");
        } else {
            for (Bin bin : binsNeedingCollection) {
                System.out.printf("ID: %s, Location: %s, Type: %s, Fill Level: %.1f%%%n", 
                               bin.getId(), bin.getLocation(), bin.getWasteType(), bin.getFillPercentage());
            }
        }
    }
    
    public void setBinManager(BinManager binManager) {
        this.binManager = binManager;
    }
} 