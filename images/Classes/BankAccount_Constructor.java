import java.util.Scanner;

class BankAccount {
    private String depositorName;
    private String accountNumber;
    private String accountType;
    private double balance;

    public BankAccount(String depositorName, String accountNumber, String accountType, double initialBalance) {
        this.depositorName = depositorName;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = initialBalance;
        System.out.println("\nAccount for " + this.depositorName + " created successfully.");
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit of $" + String.format("%.2f", amount) + " successful.");
            display();
        } else {
            System.out.println("Invalid deposit amount. Please enter a positive value.");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0) {
            if (balance >= amount) {
                balance -= amount;
                System.out.println("Withdrawal of $" + String.format("%.2f", amount) + " successful.");
                display();
            } else {
                System.out.println("Insufficient balance. Cannot withdraw.");
            }
        } else {
            System.out.println("Invalid withdrawal amount. Please enter a positive value.");
        }
    }

    public void display() {
        System.out.println("----------------------------------------");
        System.out.println("Account Holder: " + this.depositorName);
        System.out.println("Current Balance: $" + String.format("%.2f", this.balance));
        System.out.println("----------------------------------------");
    }
}

public class BankAccount_Constructor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankAccount myAccount = null;

        System.out.println("--- Create a New Bank Account ---");
        System.out.print("Enter Depositor's Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine();
        System.out.print("Enter Type of Account (e.g., Savings, Checking): ");
        String accType = scanner.nextLine();
        System.out.print("Enter Initial Balance: $");
        double initialBalance = scanner.nextDouble();
        scanner.nextLine();

        myAccount = new BankAccount(name, accNumber, accType, initialBalance);

        int choice = 0;
        while (choice != 4) {
            System.out.println("\n--- Bank Account Menu ---");
            System.out.println("1. Deposit an amount");
            System.out.println("2. Withdraw an amount");
            System.out.println("3. Display name and balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter amount to deposit: $");
                        double depositAmount = scanner.nextDouble();
                        myAccount.deposit(depositAmount);
                        break;
                    case 2:
                        System.out.print("Enter amount to withdraw: $");
                        double withdrawAmount = scanner.nextDouble();
                        myAccount.withdraw(withdrawAmount);
                        break;
                    case 3:
                        myAccount.display();
                        break;
                    case 4:
                        System.out.println("Exiting program. Thank you for banking with us!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 4.");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }
}