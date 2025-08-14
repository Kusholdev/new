package Projects;

import java.util.*;
import java.time.LocalDateTime;

public class WasteManagementSystem {
    private UserManager userManager;
    private BinManager binManager;
    private CollectionManager collectionManager;
    private NotificationSystem notificationSystem;
    private ReportingSystem reportingSystem;
    private User currentUser;
    
    public WasteManagementSystem() {
        this.userManager = new UserManager();
        this.binManager = new BinManager();
        this.collectionManager = new CollectionManager();
        this.notificationSystem = new NotificationSystem();
        this.reportingSystem = new ReportingSystem();
    }
    
    public void initializeSystem() {
        // Initialize with sample data
        userManager.initializeSampleData();
        binManager.initializeSampleData();
        collectionManager.initializeSampleData();
        System.out.println("Waste Management System initialized successfully!");
    }
    
    public void login(Scanner scanner) {
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        User user = userManager.authenticateUser(username, password);
        if (user != null) {
            this.currentUser = user;
            System.out.println("Login successful! Welcome, " + user.getName());
            showUserMenu(scanner);
        } else {
            System.out.println("Invalid credentials. Please try again.");
        }
    }
    
    public void register(Scanner scanner) {
        System.out.println("\n=== USER REGISTRATION ===");
        System.out.print("Enter name: ");
        String name = scanner.nextLine();
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine();
        System.out.print("Enter address: ");
        String address = scanner.nextLine();
        
        System.out.println("Select user type:");
        System.out.println("1. Resident");
        System.out.println("2. Staff");
        System.out.println("3. Admin");
        System.out.print("Enter choice: ");
        int userTypeChoice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        UserType userType;
        switch (userTypeChoice) {
            case 1: userType = UserType.RESIDENT; break;
            case 2: userType = UserType.STAFF; break;
            case 3: userType = UserType.ADMIN; break;
            default: userType = UserType.RESIDENT;
        }
        
        User newUser = new User(name, username, password, email, phone, address, userType);
        userManager.registerUser(newUser);
        System.out.println("Registration successful! You can now login.");
    }
    
    private void showUserMenu(Scanner scanner) {
        while (true) {
            System.out.println("\n=== USER MENU ===");
            System.out.println("1. View Bins");
            System.out.println("2. Report Issue");
            System.out.println("3. View Notifications");
            System.out.println("4. View Reports");
            
            if (currentUser.getUserType() == UserType.STAFF) {
                System.out.println("5. Collection Management");
                System.out.println("6. Route Optimization");
            }
            
            if (currentUser.getUserType() == UserType.ADMIN) {
                System.out.println("7. Admin Panel");
                System.out.println("8. System Analytics");
            }
            
            System.out.println("9. Logout");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    binManager.displayBins();
                    break;
                case 2:
                    reportIssue(scanner);
                    break;
                case 3:
                    notificationSystem.displayNotifications(currentUser);
                    break;
                case 4:
                    reportingSystem.displayReports(currentUser);
                    break;
                case 5:
                    if (currentUser.getUserType() == UserType.STAFF) {
                        collectionManager.showCollectionMenu(scanner);
                    }
                    break;
                case 6:
                    if (currentUser.getUserType() == UserType.STAFF) {
                        collectionManager.optimizeRoutes();
                    }
                    break;
                case 7:
                    if (currentUser.getUserType() == UserType.ADMIN) {
                        showAdminPanel(scanner);
                    }
                    break;
                case 8:
                    if (currentUser.getUserType() == UserType.ADMIN) {
                        reportingSystem.showAnalytics();
                    }
                    break;
                case 9:
                    currentUser = null;
                    System.out.println("Logged out successfully.");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void reportIssue(Scanner scanner) {
        System.out.println("\n=== REPORT ISSUE ===");
        System.out.println("Select issue type:");
        System.out.println("1. Bin Overflow");
        System.out.println("2. Bin Damage");
        System.out.println("3. Missed Collection");
        System.out.println("4. Hazardous Waste");
        System.out.println("5. Other");
        
        int issueType = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        System.out.print("Enter location: ");
        String location = scanner.nextLine();
        
        Issue issue = new Issue(currentUser, IssueType.values()[issueType - 1], description, location);
        notificationSystem.reportIssue(issue);
        System.out.println("Issue reported successfully!");
    }
    
    private void showAdminPanel(Scanner scanner) {
        while (true) {
            System.out.println("\n=== ADMIN PANEL ===");
            System.out.println("1. Manage Users");
            System.out.println("2. Manage Bins");
            System.out.println("3. System Configuration");
            System.out.println("4. View All Issues");
            System.out.println("5. Back to Main Menu");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    userManager.manageUsers(scanner);
                    break;
                case 2:
                    binManager.manageBins(scanner);
                    break;
                case 3:
                    showSystemConfiguration(scanner);
                    break;
                case 4:
                    notificationSystem.displayAllIssues();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void showSystemConfiguration(Scanner scanner) {
        System.out.println("\n=== SYSTEM CONFIGURATION ===");
        System.out.println("1. Set Overflow Threshold");
        System.out.println("2. Configure Notification Settings");
        System.out.println("3. Set Collection Schedule");
        System.out.println("4. Back to Admin Panel");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        switch (choice) {
            case 1:
                System.out.print("Enter new overflow threshold (0-100): ");
                int threshold = scanner.nextInt();
                binManager.setOverflowThreshold(threshold);
                System.out.println("Overflow threshold updated!");
                break;
            case 2:
                System.out.println("Notification settings updated!");
                break;
            case 3:
                System.out.println("Collection schedule updated!");
                break;
            case 4:
                return;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
} 