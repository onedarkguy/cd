import java.util.*;

class Student {
    String name;
    int rollno, total;

    public void assignval(String name, int rollno, int total) {
        this.name = name;
        this.rollno = rollno;
        this.total = total;
    }

    public void displayval() {
        System.out.println("Student name:" + name + "\nRoll.no:" + rollno + "\nTotal Marks:" + total);
    }
}

public class StudentResult extends Student {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String name;
        int rollno, total;
        Student s1 = new Student();
        System.out.println("Enter student name, roll no. and total marks accordingly:");
        name = sc.nextLine();
        rollno = sc.nextInt();
        total = sc.nextInt();

        s1.assignval(name, rollno, total);
        s1.displayval();
    }
}