class Student {
    String name;
    int age;
    String Id;

    public void printm(){
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.Id);
    }
    //Default constructor
    //   Student(){
    //     System.out.println("Constructors called");
    //   }

    // parameterized constructors
    // Student(String name , int age,String Id){
    //      this.name =name;
    //      this.age = age;
    //      this.Id =Id;
    // }

    // /copy constructor
    Student(Student s2){
        this.name= s2.name;
        this.age = s2.age;
        this.Id = s2.Id;
    }
    Student(){

    }

}
 public class OOPS{
    public static void main(String[] args){
        Student s1 = new Student();     // new =  in heap memory there allocated some space whole Object will store there 
          s1.name="Pen";                  //Student() - some thing function . in JAVA this is Constructors
          s1.age = 10;
          s1.Id = "241-15-042";
      
          Student s2 = new Student(s1);
        s2.printm();
    }
 }
