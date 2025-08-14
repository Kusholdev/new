package Practice5;
import java.util.Scanner;
public class LibraryMain {
    public static void main(String[] args) {
      Scanner sc=  new Scanner(System.in);
        Library library = new Library();

       while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. Search Book by ID");
            System.out.println("6. Search Book by Title");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter title: ");
                String title = sc.nextLine();
                System.out.print("Enter author: ");
                String author = sc.nextLine();
                Book books = new Book(id, title, author);
                library.addBook(books);
            } else if (choice == 2) {
                library.displayAllBooks();
            } else if (choice == 3) {
                System.out.print("Enter Book ID to borrow: ");
                int id = sc.nextInt();
                library.borrowBook(id);
            } else if (choice == 4) {
                System.out.print("Enter Book ID to return: ");
                int id = sc.nextInt();
                library.returnedBooks(id);
            } else if (choice == 5) {
                System.out.print("Enter Book ID to search: ");
                int id = sc.nextInt();
                library.searchBook(id);
            } else if (choice == 6) {
                System.out.print("Enter Book Title to search: ");
                String title = sc.nextLine();
                library.searchBook(title);
            } else if (choice == 7) {
                System.out.println("Thank you for using the Library system!");
                break;
            } else {
                System.out.println("Invalid choice!");
            }
        }

        sc.close();
    

    }
}
