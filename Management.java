import java.util.ArrayList;
class University{
    private String name;
    private String address;
  ArrayList<Department>departments;
    public University(String name,String address){
        this.name=name;
        this.address=address;
        this.departments= new ArrayList<>();
    }
    public void addDepartment( Department dept){
        departments.add(dept);
    }
    public void disPlayUni(){
        System.out.println("University Name: " + name + "Address : " + address);
    }

}
class Department{
    private String name;
    ArrayList<Professor>professors;
    ArrayList<Course>course;
    ArrayList<Student>student;

    public Department(String name){
        this.name = name;
        this.professors = new ArrayList<>();
        this.course = new ArrayList<>();
        this.student = new ArrayList<>();

    }

     public void addProfessors(Professor prof){
        professors.add(prof);
     }
     public void addCourse( Course c){
        course.add(c);
     }
     public void addStudent(Student std){
        student.add(std);
     }
     public void displayDepartmentDetails(){
        System.out.println("Department Name: " + name);
       
     }
}
class Professor{
  private String name;
  private String Id;
  ArrayList<Course> course;
  public Professor(String name, String Id){
    this.name = name;
    this.Id = Id;
    this.course = new ArrayList<>();
  }

  public void addCourse( Course c){
    course.add(c);
  }
  public void displayProfessor(){
    System.out.println("ProfessorName : " + name + "ID : " + Id);
  }
}
class Course{
    private String CourseName;
  private String CourseCode;
  ArrayList<Student>student;
  public Course(String CourseName,String CourseCode){
    this.CourseName =  CourseName;
    this.CourseCode = CourseCode;
    this.student = new ArrayList<>();
  }
  public void addStudent(Student std){
    student.add(std);
  }

  public void displayCourse(){
    
    System.out.println("CouseName : " + CourseName + "CourseCode: " + CourseCode);
  }
}
class Student{
 private String name;
 private String id;
 ArrayList<Course>course;
 public Student(String name, String id){
   this.name= name;
   this.id = id;
   this.course = new ArrayList<>();
 }
 public void addCourse(Course c){
    course.add(c);
 }
 public void displayStudent(){
    System.out.println("Student Name : "+  name + "Student Id : " + id);
 }
}








public class Management {
    public static void main(String[] args) {
        University uni = new University("Daffodil","Ashulia");
       
        // Department
        Department dept1  = new Department("CSE");
        uni.addDepartment(dept1);

        // Professors
        Professor prof1 =  new Professor("Siyam Al Islam" , "1002");
        Course c1 = new Course("OOP","215");
        Student s1 = new Student("Kushol" ,"241-15-042");
        
        // addded to the Department
        dept1.addProfessors(prof1);
        dept1.addCourse(c1);
        dept1.addStudent(s1);
        // added to the professor
    prof1.addCourse(c1);
    // added to Course
   c1.addStudent(s1);

//    added to student
s1.addCourse(c1);

uni.disPlayUni();
dept1.displayDepartmentDetails();
prof1.displayProfessor();
c1.displayCourse();
s1.displayStudent();
    }
}
