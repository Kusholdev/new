package Practice5;

public class Library {
    protected Book[] books = new Book[100];
    protected int count = 0;

    // Add books
    public void addBook(Book book) {
        books[count++] = book;
    }

    // display books
    public void displayAllBooks() {
        for (int i = 0; i < count; i++) {
            books[i].display();
        }
    }

    // Borrow Books
    public void borrowBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (!books[i].isBorrowed()) {
                    books[i].borrow();
                    System.out.println("Book Borrowed Successfully");

                } else {
                    System.out.println("Book is already Borrowed");
                }
                return;
            }
            System.out.println("That Books not Exist");
        }
    }

    // return Books
    public void returnedBooks(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (books[i].isBorrowed()) {
                    books[i].returned();
                    System.out.println("Book returned successfully");
                } else {
                    System.out.println("Book wasn't borrowed");
                }
                return;
            }
            System.out.println("Book is not found");
        }
    }

    /* Search method - Overloading method */
    // Search book by ID
    public void searchBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                books[i].display();
                return;
            }
            System.out.println("Book not found");
        }
    }
    // search book by title
     public void searchBook(String title){
         for (int i = 0; i < count; i++) {
            if (books[i].getTitle().equalsIgnoreCase(title)) {
                books[i].display();
                return;
            }
            System.out.println("Book not found");
        }
     }
}
