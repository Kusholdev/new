package labPerformance;
 interface ElectronicDevice {
 void PoweOn();
    
}
class Television implements ElectronicDevice{
    public void PoweOn(){
        System.out.println("Television power is on : chill and pill");
    }
  
}
class AirConditioner implements ElectronicDevice{
    public void PoweOn(){
        System.out.println("Airconditioner power is on: Fuck You");
    }
}
public class ShowRoom {
    public static void main(String[] args) {
     ElectronicDevice T1= new Television();
     T1.PoweOn();
     ElectronicDevice A1= new AirConditioner();
     A1.PoweOn();
    }
}
