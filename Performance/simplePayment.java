package Performance;

interface payment {
    void makepayment(double amount);
}

class CreditCard implements payment {
    public void makepayment(double amount) {
        System.out.println("Paid (amount) using CreditCard:$ " + amount);
    }
}

class PayPal implements payment {
    public void makepayment(double amount) {
        System.out.println("Paid(amount) using Paypal:$ " + amount);
    }
}

abstract class shape {
    abstract double getArea();

    public void showInfo() {
        System.out.println("This is a shape");
    }
}

class Circle extends shape {
    double radius;
    public Circle(double radius){
        this.radius= radius;
    }
    public double getArea( ) {
        return Math.PI * radius * radius;
    }
}

class Square extends shape {
    double side;
 public Square( double side){
    this.side= side;
 }
    public double getArea() {
        return side * side;
    }
}

public class simplePayment {
    public static void main(String[] args) {
            payment credit1 = new CreditCard();
            payment  Pal1= new PayPal();


            credit1.makepayment(100);
            Pal1.makepayment(100);

            shape cir1 = new Circle(20.0);
            shape squ1= new Square(10);
            
            cir1.showInfo();
          System.out.println("Area of a circle: "+ cir1.getArea());
          System.out.println("Area of a  square: "+ squ1.getArea());
    }
}
