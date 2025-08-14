package labPerformance;
interface Payment{
    void payBill();
}
interface DigitalPayment extends Payment{
    void payWithUPI();
}
class ECommercePlatform implements DigitalPayment{
    public void payBill(){
        System.out.println("Bill paid using standard payment method.");

    }
    public void payWithUPI(){
                System.out.println("Bill paid using UPI digital payment.");

    }
}
public class paymentSystemDemo {
    public static void main(String[] args) {
        ECommercePlatform E1 = new ECommercePlatform();
        E1.payBill();
        E1.payWithUPI();
    }
}
