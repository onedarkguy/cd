package person;

public class Teacher extends Employee {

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

    @Override
    public void display() {
        super.display();
        System.out.println("Lectures Conducted: " + lecturesConducted);
        System.out.println("Salary per Lecture: " + salaryPerLecture);
        System.out.println("Total Salary: " + totalSalary);
    }
}
