package Performance;
class Student{
    String name;
    int age;
    String grade;

    public Student(String name,int age,String grade){
        this.name= name;
        this.age= age;
        this.grade=grade;
    }
    public void showInfo(){
        System.out.println("Student name: "+name);
        System.out.println("Student age: "+age);
        System.out.println("Student grade: "+grade);
        System.out.println("--------------------------");
    }
}
public class StudentSystem {
   public static void main(String[] args) {
     Student st1= new Student("kushol",24,"A");
    Student st2 = new Student("Rimon",22,"A");
    st1.showInfo();
    st2.showInfo();
   }
}
