import java.util.Scanner;

class BankAccount {
    private String accountHolder;
    private int accountNumber;
    private double balance;

    // Constructor
    BankAccount(String name, int accNo, double initialBalance) {
        accountHolder = name;
        accountNumber = accNo;
        balance = initialBalance;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Amount Deposited Successfully");
    }

    // Withdraw Method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawal Successful");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Transfer Method
    public void transfer(double amount, int receiverAccNo) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("₹" + amount + " transferred to Account No: " + receiverAccNo);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }

    // Display Account Details
    public void displayDetails() {
        System.out.println("\n===== Account Details =====");
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }
}

public class BankApplication {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating Bank Account
        BankAccount user =
                new BankAccount("Sai Kumar", 12345678, 10000);

        int choice;

        do {
            System.out.println("\n===== BANK APPLICATION =====");
            System.out.println("1. Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Transfer Money");
            System.out.println("5. Check Balance");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    user.displayDetails();
                    break;

                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    user.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    user.withdraw(withdraw);
                    break;

                case 4:
                    System.out.print("Enter Receiver Account Number: ");
                    int accNo = sc.nextInt();

                    System.out.print("Enter transfer amount: ");
                    double transfer = sc.nextDouble();

                    user.transfer(transfer, accNo);
                    break;

                case 5:
                    user.checkBalance();
                    break;

                case 6:
                    System.out.println("Thank You for Using Bank Application");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}