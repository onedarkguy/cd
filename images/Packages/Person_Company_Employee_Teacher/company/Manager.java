package company;

import person.Employee;

public class Manager extends Employee {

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

    @Override
    public void display() {
        super.display();
        System.out.println("Salary: " + salary);
        System.out.println("Units of Sales: " + unitOfSales);
        System.out.println("Bonus: " + bonus);
    }
}
