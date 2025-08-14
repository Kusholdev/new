// package New_Lab;
  
class Person{
    public String name;
    public Person(String name){
        this.name = name;
    }
    public void showDetails(){
        System.out.println(" Persons name: " + name);
    }
}
class Employee extends Person{
    public String employeeId;
    public Employee(String employeeId,String name){
        super(name);
        this.employeeId = employeeId;
    }

    public void DisplayInfo(){
        super.showDetails();
        System.out.println( "Employee Id : " + employeeId);
    }
     
}
public class Main {
    public static void main(String[] args) {
        Employee e1 = new Employee("241-15-042","Kushol");
        
        e1.DisplayInfo();
    }
}
