package Projects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        WasteManagementSystem system = new WasteManagementSystem();
        system.initializeSystem();
        
        Scanner scanner = new Scanner(System.in);
        
        while (true) {
            System.out.println("\n=== WASTE MANAGEMENT SYSTEM ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    system.login(scanner);
                    break;
                case 2:
                    system.register(scanner);
                    break;
                case 3:
                    System.out.println("Thank you for using Waste Management System!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
} 