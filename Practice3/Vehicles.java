package Practice3;

 class Vehicle {
    public Vehicle(){
        System.out.println("Vehicles Created");
    }
}
class Car extends Vehicles{
    public Car(){
        super(); // call parent class constructors;  // that helps to override
        System.out.println("Car is created");  

    }
}

public class Vehicles {

    public static void main(String[] args) {
        Car c = new Car();
    }
}