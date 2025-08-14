package JAVAFULL;


class Vehicle{
    public void startEngine(){
        System.out.println("starting Engine with a genetic key");
    }
}

class Car extends Vehicle{

    public void startEngine(){
        System.out.println("Car Start with  a Key");
    }
}

class motorCycle extends Vehicle{
    public void startEngine(){
        System.out.println("MotorCycle starts with b Key");
    }
}


public class VehicleTest {
    
    public static void main(String[] args) {
        Vehicle v1 = new Car();
        Vehicle v2 = new motorCycle();
        v1.startEngine();
        v2.startEngine();
    }
}
