package JAVAFULL;


class employee{
    String id;
    String name;
    String salary;

    employee( String id,String name, String salary){
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void displayDetails(){
        System.out.println("ID :  " + id);
        System.out.println("Name :  "+ name);
        System.out.println("Salary : "+ salary);
        System.out.println("----------------------");
    }
}



public class EmployeeManagement {
    public static void main(String[] args) {
           employee[] employees = new employee[3];


    employees[0] = new employee("1001","Aman","10000");
    employees[1] = new employee("1002","Biman" , "20000"); 
    employees[2] = new employee("1003" ,"Kushol","30000");


    // for(Datatype VariableName : arrayname) - structure of foreach loop
    for (employee employee : employees) {
        employee.displayDetails();
    }
    }
 
}
