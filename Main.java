import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank myBank = new Bank();
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Java Banking Application!");

        while (true) {
            System.out.print("\nEnter Account Number (or 0 to shut down): ");
            int accNum = scanner.nextInt();
            
            if (accNum == 0) break;

            System.out.print("Enter PIN: ");
            int pin = scanner.nextInt();

            BankAccount userAccount = myBank.findAccount(accNum, pin);

            if (userAccount != null) {
                System.out.println("Welcome back, " + userAccount.getName() + "!");
                myBank.performTransaction(userAccount);
            }
        }
        
        System.out.println("Thank you for using our bank. Goodbye!");
        scanner.close();
    }
}