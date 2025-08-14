package Practice4;
// Student management System
public class Student {
    private String name;
    private int roll;
    private String dept;

    public Student(String name, int roll,String dept){
        this.name = name;
        this.roll = roll;
        this.dept = dept;
    }
    public int getRoll(){
        return roll;
    }
    public void display(){
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Department: " + dept);
    }
}
