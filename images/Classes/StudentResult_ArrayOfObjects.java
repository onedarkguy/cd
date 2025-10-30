import java.util.Scanner;

class Student {
    String name;
    int rollno;
    int total;

    // A constructor is a better way to assign initial values
    public Student(String name, int rollno, int total) {
        this.name = name;
        this.rollno = rollno;
        this.total = total;
    }

    public void displayval() {
        System.out.println("-----------------------------------");
        System.out.println("Student name: " + name);
        System.out.println("Roll.no: " + rollno);
        System.out.println("Total Marks: " + total);
        System.out.println("-----------------------------------");
    }
}

public class StudentResult_ArrayOfObjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int numStudents = sc.nextInt();
        sc.nextLine();
        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nEnter details for Student " + (i + 1) + ":");
            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter roll no.: ");
            int rollno = sc.nextInt();

            System.out.print("Enter total marks: ");
            int total = sc.nextInt();
            sc.nextLine();
            students[i] = new Student(name, rollno, total);
        }

        System.out.println("\n--- Displaying Student Details ---");
        for (int i = 0; i < numStudents; i++) {
            students[i].displayval();
        }

        sc.close();
    }
}