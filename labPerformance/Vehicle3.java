package labPerformance;

abstract class Vehicle4 {

    Vehicle4() {
        System.out.println("Vehicle is created");
    }

}

class Bus3 extends Vehicle4 {
    Bus3() {
        System.out.println("Bus is created");
    }
}

class Van extends Vehicle4{
    Van() {
        System.out.println("Van is created");
    }
}

public class Vehicle3 {
    public static void main(String[] args) {
        Bus3 B1 = new Bus3();

        Van V1 = new Van();
    }
}
