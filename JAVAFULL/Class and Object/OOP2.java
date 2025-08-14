 class Student2 {
    String name;
    int age;
    String Id;

    // polymorphism- method overloading
    public void printInfo( int age){
        System.out.println(age);
    }
    public void printInfo(String name){
        System.out.println(name);
    }
    public void printInfo(String name , int age){
        System.out.println(name+" "+age);
    }
}

public class OOP2{
    public static void main(String[] args){
        Student2 s1 = new Student2();
        s1.name= "aman";
        s1.age =10;
        s1.Id = "241-15-0421";
        s1.printInfo(s1.name);
        s1.printInfo(s1.name,s1.age);
        s1.printInfo(s1.age);

    }
}
