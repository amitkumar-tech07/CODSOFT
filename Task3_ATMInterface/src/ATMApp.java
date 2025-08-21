import java.util.Scanner;

public class ATMApp {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Setup your account:");
            System.out.print("Account Number: ");
            String accNo = sc.nextLine().trim();

            System.out.print("Holder Name   : ");
            String name = sc.nextLine().trim();

            double opening = readOpening(sc, "Opening Balance (₹): ");

            BankAccount account = new BankAccount(accNo, name, opening);
            ATM atm = new ATM(account, sc);
            atm.start();
        }
    }

    private static double readOpening(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String raw = sc.nextLine().trim();
            try {
                double x = Double.parseDouble(raw);
                if (x < 0) {
                    System.out.println("Opening balance cannot be negative.");
                    continue;
                }
                return x;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
