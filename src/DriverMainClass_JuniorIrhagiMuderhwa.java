import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DriverMainClass_JuniorIrhagiMuderhwa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<BankAccount_JIM> accounts = new ArrayList<>();

        System.out.println(" create 3 accounts ");

        // Account 1 - fixed starting balance
        System.out.print("Enter Account #1 number starts with $1500 ");
        String acc1Num = sc.nextLine();
        BankAccount_JIM acc1 = new BankAccount_JIM(acc1Num, 1500.00);
        accounts.add(acc1);

        // Account 2
        System.out.print("Enter Account #2 number: ");
        String acc2Num = sc.nextLine();
        System.out.print("Is this savings account? (y/n): ");
        boolean acc2Savings = sc.nextLine().trim().equalsIgnoreCase("y");
        System.out.print("Please enter the balance to start with: ");
        double acc2Init = readPositive(sc);

        BankAccount_JIM acc2 = acc2Savings
                ? new SavingsAccount_JIM(acc2Num, acc2Init)
                : new BankAccount_JIM(acc2Num, acc2Init);
        accounts.add(acc2);

        // Account 3
        System.out.print("Enter Account #3 number: ");
        String acc3Num = sc.nextLine();
        System.out.print("Is this savings account? (y/n): ");
        boolean acc3Savings = sc.nextLine().trim().equalsIgnoreCase("y");
        System.out.print("Please enter the balance to start with: ");
        double acc3Init = readPositive(sc);

        BankAccount_JIM acc3 = acc3Savings
                ? new SavingsAccount_JIM(acc3Num, acc3Init)
                : new BankAccount_JIM(acc3Num, acc3Init);
        accounts.add(acc3);

        // Display created accounts
        System.out.println("\nCreated Accounts:");
        for (int i = 0; i < accounts.size(); i++) {
            System.out.println("  #" + (i + 1) + " -> " + accounts.get(i));
        }

        // === Interactive required runs ===
        System.out.println("\n Required Runs on Account #1");

        // Run 1 - Deposit
        System.out.print("Enter amount to deposit into Account #1: ");
        double depositAmount = readPositive(sc);
        accounts.get(0).deposit(depositAmount);
        System.out.printf("New balance after depositing: $%.2f%n", accounts.get(0).getBalance());

        // Run 2 - Withdraw
        System.out.print("\nEnter amount to withdraw from Account #1: ");
        double withdraw1 = readPositive(sc);
        try {
            accounts.get(0).withdraw(withdraw1);
            System.out.printf("New balance after withdrawing: $%.2f%n", accounts.get(0).getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }

        // Run 3 - Withdraw again
        System.out.print("\nEnter another amount to withdraw from Account #1: ");
        double withdraw2 = readPositive(sc);
        try {
            accounts.get(0).withdraw(withdraw2);
            System.out.printf("New balance after withdrawing: $%.2f%n", accounts.get(0).getBalance());
        } catch (IllegalArgumentException ex) {
            System.out.println("Withdrawal failed: " + ex.getMessage());
        }

        // === SavingsAccount rule test ===
        System.out.println("\nif any savings were created");
        for (BankAccount_JIM acc : accounts) {
            if (acc instanceof SavingsAccount_JIM) {
                System.out.println("Account seemed to be created as saving account: " + acc.getAccountNumber());
                try {
                    acc.withdraw(acc.getBalance() - 49.99);
                } catch (IllegalArgumentException ex) {
                    System.out.println("  Expected block: " + ex.getMessage());
                }
            }
        }

        sc.close();
        System.out.println("\nDone.");
    }

    // Helper to ensure positive numbers only
    private static double readPositive(Scanner sc) {
        while (true) {
            try {
                double value = Double.parseDouble(sc.nextLine().trim());
                if (value < 0) throw new NumberFormatException();
                return value;
            } catch (Exception e) {
                System.out.print("  Enter a valid positive number: ");
            }
        }
    }
}
