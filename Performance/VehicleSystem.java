package Performance;
class Vehicle{
    String brand;
    String color;
    public Vehicle(String brand,String color){
        this.brand=brand;
        this.color=color;
    }
    public void showDetails(){
        System.out.println("Brand name: "+ brand);
        System.out.println("Vehicle color: "+ color);
    }
}
class Car extends Vehicle{
    int doors;
    public Car(String brand,String color,int doors){
        super(brand,color);
        this.doors=doors;
    }
    public void showCarDetails(){
     super.showDetails();
        System.out.println("Door number: "+ doors);
    }
}
public class VehicleSystem {
    public static void main(String[] args) {
        Car c1= new Car("Toyota","Red",4);
        c1.showCarDetails();
    }
}
