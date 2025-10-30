
import java.util.Scanner;

class Employee {

    protected String code;
    protected String name;

    public Employee(String code, String name) {
        this.code = code;
        this.name = name;
    }

    public void display() {
        System.out.println("Employee Code: " + code);
        System.out.println("Employee Name: " + name);
    }
}

class Teacher extends Employee {

    private int lecturesConducted;
    private double salaryPerLecture;
    private double totalSalary;

    public Teacher(String code, String name, int lecturesConducted, double salaryPerLecture) {
        super(code, name);
        this.lecturesConducted = lecturesConducted;
        this.salaryPerLecture = salaryPerLecture;
        this.totalSalary = 0;
    }

    public void calculate() {
        totalSalary = lecturesConducted * salaryPerLecture;
    }

    public void display() {
        super.display();
        System.out.println("Lectures Conducted: " + lecturesConducted);
        System.out.println("Salary per Lecture: " + salaryPerLecture);
        System.out.println("Total Salary: " + totalSalary);
    }
}

class Manager extends Employee {

    private double salary;
    private int unitOfSales;
    private double bonus;

    public Manager(String code, String name, double salary, int unitOfSales) {
        super(code, name);
        this.salary = salary;
        this.unitOfSales = unitOfSales;
        this.bonus = 0;
    }

    public void calculate() {
        if (unitOfSales < 100) {
            bonus = 0.10 * salary;
        } else if (unitOfSales >= 100 && unitOfSales < 200) {
            bonus = 0.15 * salary;
        } else {
            bonus = 0.20 * salary;
        }
    }

    public void display() {
        super.display();
        System.out.println("Salary: " + salary);
        System.out.println("Units of Sales: " + unitOfSales);
        System.out.println("Bonus: " + bonus);
    }
}

public class EmployeeManagement {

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

        System.out.print("\nEnter details for Manager:\nEmployee Code: ");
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
