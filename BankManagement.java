
import java.util.Scanner;

public class BankManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 1000;
        int choice;

        do {
            System.out.println("\n--- BANK MANAGEMENT ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();

                if (amount > 0) {
                    balance = balance + amount;
                    System.out.println("Amount Deposited Successfully");
                } else {
                    System.out.println("Invalid Amount");
                }

            } else if (choice == 2) {
                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();

                if (amount > 0 && amount <= balance) {
                    balance = balance - amount;
                    System.out.println("Amount Withdrawn Successfully");
                } else {
                    System.out.println("Insufficient Balance or Invalid Amount");
                }

            } else if (choice == 3) {
                System.out.println("Current Balance: " + balance);

            } else if (choice == 4) {
                System.out.println("Thank You!");

            } else {
                System.out.println("Invalid Choice");
            }

        } while (choice != 4);

        sc.close();
    }
}
