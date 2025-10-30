import java.util.Scanner;

abstract class BankAccount {
    protected double balance;

    BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public abstract void deposit(double amount);

    public abstract void withdraw(double amount);

    public abstract void display();
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " into Savings Account.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from Savings Account.");
        } else {
            System.out.println("Insufficient balance in Savings Account.");
        }
    }

    public void display() {
        System.out.println("Savings Account Balance: " + balance);
    }
}

class CheckingAccount extends BankAccount {

    CheckingAccount(double initialBalance) {
        super(initialBalance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited " + amount + " into Checking Account.");
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrew " + amount + " from Checking Account.");
        } else {
            System.out.println("Insufficient balance in Checking Account.");
        }
    }

    public void display() {
        System.out.println("Checking Account Balance: " + balance);
    }
}

class Customer {
    private String name;
    private String accountNumber;

    public void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Customer Name: ");
        name = sc.nextLine();
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextLine();
    }

    public void display() {
        System.out.println("Customer Name: " + name);
        System.out.println("Account Number: " + accountNumber);
    }
}

// Main class
public class BankAccount_AbstractClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Accept customer details
        Customer c = new Customer();
        c.accept();
        c.display();

        // Create SavingsAccount
        SavingsAccount sa = new SavingsAccount(5000);
        sa.deposit(1500);
        sa.withdraw(2000);
        sa.display();

        // Create CheckingAccount
        CheckingAccount ca = new CheckingAccount(3000);
        ca.deposit(1000);
        ca.withdraw(500);
        ca.display();
    }
}
