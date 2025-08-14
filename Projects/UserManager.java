package Projects;

import java.util.*;
import java.util.Scanner;

public class UserManager {
    private Map<String, User> users;
    private User currentUser;
    
    public UserManager() {
        this.users = new HashMap<>();
    }
    
    public void initializeSampleData() {
        // Create sample users
        User admin = new User("Admin User", "admin", "admin123", "admin@wms.com", "1234567890", "Admin Address", UserType.ADMIN);
        User staff1 = new User("John Staff", "staff1", "staff123", "john@wms.com", "1234567891", "Staff Address 1", UserType.STAFF);
        User staff2 = new User("Jane Staff", "staff2", "staff123", "jane@wms.com", "1234567892", "Staff Address 2", UserType.STAFF);
        User resident1 = new User("Alice Resident", "resident1", "resident123", "alice@email.com", "1234567893", "Resident Address 1", UserType.RESIDENT);
        User resident2 = new User("Bob Resident", "resident2", "resident123", "bob@email.com", "1234567894", "Resident Address 2", UserType.RESIDENT);
        
        registerUser(admin);
        registerUser(staff1);
        registerUser(staff2);
        registerUser(resident1);
        registerUser(resident2);
    }
    
    public void registerUser(User user) {
        if (!users.containsKey(user.getUsername())) {
            users.put(user.getUsername(), user);
            System.out.println("User registered successfully: " + user.getName());
        } else {
            System.out.println("Username already exists. Please choose a different username.");
        }
    }
    
    public User authenticateUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.authenticate(password)) {
            return user;
        }
        return null;
    }
    
    public User getUserByUsername(String username) {
        return users.get(username);
    }
    
    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }
    
    public List<User> getUsersByType(UserType userType) {
        List<User> filteredUsers = new ArrayList<>();
        for (User user : users.values()) {
            if (user.getUserType() == userType) {
                filteredUsers.add(user);
            }
        }
        return filteredUsers;
    }
    
    public void updateUser(User user) {
        if (users.containsKey(user.getUsername())) {
            users.put(user.getUsername(), user);
            System.out.println("User updated successfully.");
        } else {
            System.out.println("User not found.");
        }
    }
    
    public void deleteUser(String username) {
        if (users.containsKey(username)) {
            User user = users.get(username);
            user.setActive(false);
            System.out.println("User deactivated successfully.");
        } else {
            System.out.println("User not found.");
        }
    }
    
    public void manageUsers(Scanner scanner) {
        while (true) {
            System.out.println("\n=== USER MANAGEMENT ===");
            System.out.println("1. View All Users");
            System.out.println("2. View Users by Type");
            System.out.println("3. Update User");
            System.out.println("4. Deactivate User");
            System.out.println("5. Back to Admin Panel");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    displayAllUsers();
                    break;
                case 2:
                    displayUsersByType(scanner);
                    break;
                case 3:
                    updateUserDetails(scanner);
                    break;
                case 4:
                    deactivateUser(scanner);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void displayAllUsers() {
        System.out.println("\n=== ALL USERS ===");
        for (User user : users.values()) {
            System.out.printf("Username: %s, Name: %s, Type: %s, Status: %s%n", 
                           user.getUsername(), user.getName(), user.getUserType(), 
                           user.isActive() ? "Active" : "Inactive");
        }
    }
    
    private void displayUsersByType(Scanner scanner) {
        System.out.println("Select user type:");
        System.out.println("1. Residents");
        System.out.println("2. Staff");
        System.out.println("3. Admins");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        UserType userType;
        switch (choice) {
            case 1: userType = UserType.RESIDENT; break;
            case 2: userType = UserType.STAFF; break;
            case 3: userType = UserType.ADMIN; break;
            default: userType = UserType.RESIDENT;
        }
        
        List<User> filteredUsers = getUsersByType(userType);
        System.out.println("\n=== " + userType.getDisplayName().toUpperCase() + " ===");
        for (User user : filteredUsers) {
            System.out.printf("Username: %s, Name: %s, Status: %s%n", 
                           user.getUsername(), user.getName(), 
                           user.isActive() ? "Active" : "Inactive");
        }
    }
    
    private void updateUserDetails(Scanner scanner) {
        System.out.print("Enter username to update: ");
        String username = scanner.nextLine();
        
        User user = getUserByUsername(username);
        if (user != null) {
            System.out.println("Current user details:");
            System.out.printf("Name: %s, Email: %s, Phone: %s%n", 
                           user.getName(), user.getEmail(), user.getPhone());
            
            System.out.print("Enter new name (or press Enter to skip): ");
            String newName = scanner.nextLine();
            if (!newName.isEmpty()) {
                user.setName(newName);
            }
            
            System.out.print("Enter new email (or press Enter to skip): ");
            String newEmail = scanner.nextLine();
            if (!newEmail.isEmpty()) {
                user.setEmail(newEmail);
            }
            
            System.out.print("Enter new phone (or press Enter to skip): ");
            String newPhone = scanner.nextLine();
            if (!newPhone.isEmpty()) {
                user.setPhone(newPhone);
            }
            
            updateUser(user);
        } else {
            System.out.println("User not found.");
        }
    }
    
    private void deactivateUser(Scanner scanner) {
        System.out.print("Enter username to deactivate: ");
        String username = scanner.nextLine();
        deleteUser(username);
    }
} 
