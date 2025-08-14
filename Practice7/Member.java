package Practice7;

class Member {
    private String name;
    private String id;
    private Book[] borrowedBooks;


     // Constructor
    public Member(String name, String id, Book[] borrowedBooks) {
        this.name = name;
        this.id = id;
        this.borrowedBooks = borrowedBooks;
    }
     // Getters
    public String getName() { return name; }
    public String getId() { return id; }
    public Book[] getBorrowedBooks() { return borrowedBooks; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setId(String id) { this.id = id; }
    public void setBorrowedBooks(Book[] borrowedBooks) {
        this.borrowedBooks = borrowedBooks;
    }
}
