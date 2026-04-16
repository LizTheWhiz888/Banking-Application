import java.util.ArrayList;
import java.util.Scanner;

public class Bank {
    private ArrayList<BankAccount> accounts;

    public Bank() {
        accounts = new ArrayList<>();

        accounts.add(new BankAccount(1001, 1234, "John Doe", 500.00));
        accounts.add(new BankAccount(1002, 2345, "Jane Smith", 1200.00));
        accounts.add(new BankAccount(1003, 3456, "Alice Johnson", 850.00));
    }

    public BankAccount findAccount(int accountNumber, int pin) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                if (account.validatePin(pin)) {
                    return account;
                } else {
                    System.out.println("Incorrect PIN.");
                    return null;
                }
            }
        }
        System.out.println("Account not found.");
        return null;
    }

    public void performTransaction(BankAccount account) {
        Scanner scanner = new Scanner(System.in);
        boolean stayLoggedIn = true;

        while (stayLoggedIn) {
            System.out.println("\n--- Transaction Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    account.checkBalance();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ");
                    double dAmount = scanner.nextDouble();
                    account.deposit(dAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double wAmount = scanner.nextDouble();
                    account.withdraw(wAmount);
                    break;
                case 4:
                    stayLoggedIn = false;
                    System.out.println("Logged out successfully.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}