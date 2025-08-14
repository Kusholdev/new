package Practice5;

public class Book {
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;

    public Book(int id,String title,String author){
        this.id = id;
        this.title = title;
        this.author = author;
        this.isBorrowed = false;
    }
    public int getId(){
        return id;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
    public boolean isBorrowed(){
        return isBorrowed;
    }
    public void borrow(){
        isBorrowed = true;
    }
    public void returned(){
        isBorrowed = false;
    }
     public void display() {
        System.out.println("ID: " + id + ", Title: " + title + ", Author: " + author + ", Borrowed: " + (isBorrowed ? "Yes" : "No"));
    }

}
