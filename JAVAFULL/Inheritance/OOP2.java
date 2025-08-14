package JAVAFULL.Inheritance;
class Shape{              //parent classs
    String color; 

    public void area(){
        System.out.println("Displays area");
    }
}

// single level inheritance
class Triangle extends Shape{  //subclass
    
    public void area (int l ,int h){
        System.out.println(1/2*l*h);
    }
}

// multilevel inheritance
class EquilateralTriangle extends Triangle{
    public void area (int l ,int h){
        System.out.println(1/2*l*h);
    }
}

// Hierarchial inheritance
class circle extends Shape{         //one base class multuple Derived class based on same base class like here Shape
    public void area(int r){
        System.out.println((3.14)*r*r);
    }
}

public class OOP2 {
    public static void main(String[] args){
        Triangle T1 = new Triangle();
        T1.color = "Red";
    }
}
