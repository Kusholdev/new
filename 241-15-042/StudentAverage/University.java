package StudentAverage;

public class University {
    public static void main(String[] args){

        Student std1 = new Student();
        Student std2 = new Student();
        // 1st student
        std1.name="Kushol";
        std1.id="241-15-042";
        std1.marks=new int[] {85,90,50};

        // 2nd student
        std2.name ="Siyam";
        std2.id="241-15-048";
        std2.marks = new int[]{60,100,50};
     
          // Print details for 1st student
        System.out.println("Student 1:");
        System.out.println("Name: " + std1.name);
        System.out.println("ID: " + std1.id);
        System.out.println("Total Marks: " + std1.getTotal());
        System.out.println("Average Marks: " + std1.getAverage());
        System.out.println();

        // Print details for 2nd student
        System.out.println("Student 2:");
        System.out.println("Name: " + std2.name);
        System.out.println("ID: " + std2.id);
        System.out.println("Total Marks: " + std2.getTotal());
        System.out.println("Average Marks: " + std2.getAverage());


    }

}
