package Practice7;

public class LibraryList {
    public static void main(String[] args) {
        Book b1 = new Book("Java Basics", "James Gosling", "ISBN001");
        Book b2 = new Book("OOP in Java", "Herbert Schildt", "ISBN002");

        Book[] booksForStudent = { b1 };
        Book[] booksForTeacher = { b1, b2 };

        Student s1 = new Student("Alice", "S101", booksForStudent);
        Teacher t1 = new Teacher("Mr. Smith", "T202", booksForTeacher);

        System.out.println("Student: " + s1.getName());
        for (Book b : s1.getBorrowedBooks()) {
            System.out.println("Borrowed Book: " + b.getTitle());
        }

        System.out.println("\nTeacher: " + t1.getName());
        for (Book b : t1.getBorrowedBooks()) {
            System.out.println("Borrowed Book: " + b.getTitle());
        }
    }
}

