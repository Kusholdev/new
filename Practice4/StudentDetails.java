package Practice4;

import java.util.Scanner;

public class StudentDetails {
    public static void main(String[] args) {
        Student[] students = new Student[100];
        Scanner sc = new Scanner(System.in);
        int count = 0;
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search by Roll");
            System.out.println("4. Exit");
            int choice = sc.nextInt();
            if (choice == 1) {
                // enter student Info
                System.out.println("enter Name: ");
                String name = sc.next();
                System.out.println("Enter roll : ");
                int roll = sc.nextInt();
                System.out.println("Enter Depratment: ");
                String dept = sc.next();
                students[count++] = new Student(name, roll, dept);
            }
            // view all student
            if (choice == 2) {
                for (int i = 0; i < count; i++) {
                    students[i].display();
                    System.out.println("-----------------");
                }
            }
            // search student by their roll
            if (choice == 3) {
                System.out.println("Enter the student roll: ");
                int roll = sc.nextInt();
                boolean found = false;
                for (int i = 0; i < count; i++) {
                    if (students[i].getRoll() == roll) {
                       students[i].display();
                       found = true;
                    }
                    if(!found){
                        System.out.println("That roll Student not exist");
                    
                    }
                }

            }

        }
    }
}
