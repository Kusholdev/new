package labPerformance;
abstract class FoodItem{
    abstract void calculatePrice();
     void printBill (){
        System.out.println("Thank You");
    }
}

 class Pizza extends FoodItem{
    void calculatePrice(){
        double basePrice = 500.0;
        double tax = basePrice * 0.10;
        double discount = 60;
        double finalPrice = basePrice + tax - discount;
        System.out.println("Pizza final price : "+ finalPrice +"Tk");
    }
}
 class Burger extends FoodItem{
    void calculatePrice(){
        double basePrice = 900.0;
        double tax = basePrice * 0.10;
        double discount = 90;
        double finalPrice = basePrice + tax - discount;
        System.out.println("Burger final price : "+ finalPrice +"Tk");
    }
}
 class Pasta extends FoodItem{
    void calculatePrice(){
        double basePrice = 800.0;
        double tax = basePrice * 0.10;
        double discount = 70;
        double finalPrice = basePrice + tax - discount;
        System.out.println("Pasta final price : "+ finalPrice +"Tk");
    }
}
public class Restaurant {
    public static void main(String[] args) {
        Pizza p1 = new Pizza();
        p1.calculatePrice();
        Burger B1 = new Burger();
        B1.calculatePrice();

        Pasta pa1 = new Pasta();
        pa1.calculatePrice();
    }
}
