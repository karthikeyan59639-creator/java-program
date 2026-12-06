import java.util.Scanner;

interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void showBalance();
}

class SavingsAccount implements Account {

    private double balance;

    // Constructor
    SavingsAccount(double balance) {
        this.balance = balance;
    }

    
    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
        } else {
            balance += amount;
            System.out.println("Deposit successful, Balance = " + balance);
        }
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful, Balance = " + balance);
        }
    }

    // Show balance method
    public void showBalance() {
        System.out.println("Current Balance = " + balance);
    }
}

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Student Details
        System.out.println("================================");
        System.out.println("       BANKING SYSTEM");
        System.out.println("================================");
        System.out.println("Name       : A Karthikeyan");
        System.out.println("Register No: 2117250020186");
        System.out.println("================================");

        // Initial Balance
        double initialBalance;

        do {
            System.out.print("Enter Initial Balance: ");
            initialBalance = sc.nextDouble();

            if (initialBalance < 0) {
                System.out.println("Initial balance cannot be negative");
            }

        } while (initialBalance < 0);

        // Create Account
        Account acc = new SavingsAccount(initialBalance);

        int choice;

        do {
            System.out.println("\n========== MENU ==========");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Show Balance");
            System.out.println("4. Exit");
            System.out.println("==========================");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Amount: ");
                    acc.deposit(sc.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter Amount: ");
                    acc.withdraw(sc.nextDouble());
                    break;

                case 3:
                    acc.showBalance();
                    break;

                case 4:
                    System.out.println("Thank you for using Banking System!");
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 4);

        sc.close();
    }
}