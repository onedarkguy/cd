
import company.Manager;
import java.util.Scanner;
import person.Teacher;

public class PackageDemo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter details for Teacher:");
        System.out.print("Employee Code: ");
        String tCode = sc.nextLine();
        System.out.print("Employee Name: ");
        String tName = sc.nextLine();
        System.out.print("Number of lectures conducted: ");
        int lecturesConducted = sc.nextInt();
        System.out.print("Salary per lecture: ");
        double salaryPerLecture = sc.nextDouble();
        sc.nextLine(); 

        Teacher teacher = new Teacher(tCode, tName, lecturesConducted, salaryPerLecture);
        teacher.calculate();

        System.out.println("\nEnter details for Manager:");
        System.out.print("Employee Code: ");
        String mCode = sc.nextLine();
        System.out.print("Employee Name: ");
        String mName = sc.nextLine();
        System.out.print("Salary: ");
        double salary = sc.nextDouble();
        System.out.print("Unit of sales: ");
        int unitOfSales = sc.nextInt();

        Manager manager = new Manager(mCode, mName, salary, unitOfSales);
        manager.calculate();

        System.out.println("\n--- Teacher Details ---");
        teacher.display();

        System.out.println("\n--- Manager Details ---");
        manager.display();

        sc.close();
    }
}
