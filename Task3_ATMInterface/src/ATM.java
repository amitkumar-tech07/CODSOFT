import java.util.Scanner;

public class ATM {
    private final BankAccount account;
    private final Scanner sc;

    public ATM(BankAccount account, Scanner sc) {
        this.account = account;
        this.sc = sc;
    }

    public void start() {
        System.out.println("🏧 Welcome, " + account.getHolderName() + " (A/C " + account.getAccountNumber() + ")");
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose option: ", 1, 4);
            switch (choice) {
                case 1 -> handleDeposit();
                case 2 -> handleWithdraw();
                case 3 -> System.out.printf("💼 Current Balance: ₹%.2f\n", account.getBalance());
                case 4 -> {
                    System.out.println("👋 Thank you for using our ATM.");
                    running = false;
                }
            }
        }
    }

    private void printMenu() {
        System.out.println("\n----- ATM Menu -----");
        System.out.println("1) Deposit");
        System.out.println("2) Withdraw");
        System.out.println("3) Check Balance");
        System.out.println("4) Exit");
    }

    private void handleDeposit() {
        double amt = readDouble("Enter amount to deposit: ");
        if (account.deposit(amt)) {
            System.out.printf("✅ Deposited ₹%.2f. New balance: ₹%.2f\n", amt, account.getBalance());
        } else {
            System.out.println("❌ Invalid deposit amount.");
        }
    }

    private void handleWithdraw() {
        double amt = readDouble("Enter amount to withdraw: ");
        if (amt > account.getBalance()) {
            System.out.println("⚠️ Insufficient balance.");
            return;
        }
        if (account.withdraw(amt)) {
            System.out.printf("✅ Withdrawn ₹%.2f. New balance: ₹%.2f\n", amt, account.getBalance());
        } else {
            System.out.println("❌ Invalid withdrawal amount.");
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                int x = Integer.parseInt(raw);
                if (x < min || x > max) {
                    System.out.println("Enter a number between " + min + " and " + max + ".");
                    continue;
                }
                return x;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                double x = Double.parseDouble(raw);
                if (x <= 0) {
                    System.out.println("Amount must be positive.");
                    continue;
                }
                return x;
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Try again.");
            }
        }
    }
}
