class Pen{
    String color;
    String type;

    public void write(){
        System.out.println("Write Something");
    }
    public void display(){
        System.out.println(this.color);  // this will tell us which one trying to access the color 
    }
}

public class OPPS{
      public static void main (String[] args){
       Pen pen1 = new Pen();
       Pen pen2 = new Pen();
        pen1.color = "RED";
        pen1.type ="gel";
        // pen1.write();

        pen2.color="Blue";
        pen2.type = "Ball";
        
        pen1.display();
        pen2.display();
        
      }
}