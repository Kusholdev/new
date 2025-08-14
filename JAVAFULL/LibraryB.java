package JAVAFULL;
class Book1{
    String title;
    String author;
    double price;

    // default constructor
    Book1(){
      this.title = "Have No Title";
      this.author = "Unknown Author";
      this.price = 0.0;
    }
    // parameterized constructor
    Book1(String title, String author, double price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public void displayDetails(){
        System.out.println("Title :  "+ title);
        System.out.println("Author :  "+ author);
        System.out.println("Price :  "+ price);
        System.out.println("-----------------");
    }
}
public class LibraryB {
    public static void main(String[] args) {
        // uses of Default constructors;
        Book1 Book = new Book1();
        Book.displayDetails();

        // uses of parameterized constructor;
        Book1[] books = new Book1[5];
        books[0] = new Book1("Java","Richard",2000.00);
        books[1] = new Book1("Java Physics","Richao",200.00);
        books[2] = new Book1("","Aman",299.00);
        books[3] = new Book1("OOP concepts","Kushol",300.00);
        books[4] = new Book1("OOP concepts","",300.00);

        for (Book1 book : books) {
            book.displayDetails();
        }
    }
}
