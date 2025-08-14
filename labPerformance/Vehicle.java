package labPerformance;

abstract class Vehicle2 {
    abstract void start();

    void stop(){
        System.out.println("Vehicle Stopped");
    }
}

class Car extends Vehicle2{
    //  override
    void start(){
        System.out.println("Car startinh");
    }
}
class Bus extends Vehicle2{

//   Override
void start(){
    System.out.println("Bus started");
}
}
public class Vehicle {

    public static void main(String[] args) {
        Car c1 = new Car();
        c1.start();
        Bus B1 = new Bus();
        B1.start();
        
    }
}
