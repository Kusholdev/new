/**Inheritance and Polymorphism (Shapes)
 * Create base class Shape with a method area()
 *Create derived classes Rectangle and Circle that override area()
 * Use polymorphism to call the area() method.
 */





package JAVAFULL;

import java.security.PublicKey;

class Shape {
    public void area(){
        System.out.println("Area of Shape");
    }
}
    class Rectangle extends Shape{
        double length ,width;
        Rectangle(double l,double w){
           length = l;
           width = w;
        }
        public void area(){
            System.out.println("Rectangle area: " + (length * width));
        }
    }

    class Circle extends Shape{
        double r;
        Circle(double r){
            this.r = r;
        }
        public void area(){
            System.out.println("Circle Area : " + (Math.PI*r*r));
        }
    }
public class  Main {
   public static void main(String[] args) {
        Shape s = new Rectangle(10,20);
        Shape s1 = new Circle(10);
        s.area();
        s1.area();
        
    }

    
}
   
