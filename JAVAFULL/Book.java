package JAVAFULL;

public class Book {
     String title;
     double price;
     
     Book(String title, double price){
        this.price=price;
        this.title = title;
     }
     public void display(){
                System.out.println("Title: " + title + ", Price: " + price);

     }
     public void setPrice( int price){
        this.price= price;
     }
     public void setPrice(double price){
        this.price=  price;
     }

     public static void main(String[] args){

        Book B1 = new Book("JaVa",100);
        B1.display();
        B1.setPrice(599.39);
         B1.display();
         B1.setPrice(10);
         B1.display();
     }
}
