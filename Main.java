import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("   3bood INTERNATIONAL BANK - SYS INIT    ");
        System.out.println("==========================================\n");

        Bank myBank = new Bank("Boudi International Bank");
        Customer boudi = new Customer("CUST-001", "Boudi");

        SavingsAccount boudiSavings = new SavingsAccount("SAV-101", 1000.0, boudi, 0.05, 0);
        checkingAccount boudiChecking = new checkingAccount("CHK-102", 500.0, boudi, 200.0, 2.0);
        loanAccount boudiLoan = new loanAccount("LON-103", 5000.0, boudi, 0.10, 5000.0);

        boudi.addAccount(boudiSavings);
        boudi.addAccount(boudiChecking);
        boudi.addAccount(boudiLoan);
        myBank.registerCustomer(boudi);

        System.out.println("[SYSTEM] Executing Standard Transactions...");
        boudiSavings.deposit(500);
        boudiChecking.withdraw(100);
        boudiLoan.deposit(1000);
        System.out.println("[SUCCESS] Transactions completed.\n");

        System.out.println("[SYSTEM] Initiating Internal Transfer...");
        System.out.println("         Moving $200.00 from SAV-101 to CHK-102");
        boudiSavings.transfer(boudiChecking, 200);
        System.out.println("         New Savings Balance: $" + boudiSavings.getbalance());
        System.out.println("         New Checking Balance: $" + boudiChecking.getbalance() + "\n");

        System.out.println("[SYSTEM] Triggering End-Of-Month Batch Process...");
        myBank.applyMonthlyInterest();
        System.out.println("         Interest applied successfully.");
        System.out.println("         Savings Balance updated: $" + boudiSavings.getbalance());
        System.out.println("         Loan Principal updated: $" + boudiLoan.getbalance() + "\n");

        System.out.println("[SYSTEM] Processing Government Tax Collection...");
        double taxesCollected = myBank.collectTaxes();
        System.out.println("         Total Taxes Deducted: $" + taxesCollected + "\n");

        System.out.println("[SYSTEM] Running Security & Compliance Checks...");
        try {
            System.out.print("         Test 1 (Invalid Loan Withdrawal): ");
            boudiLoan.withdraw(100);
        } catch (Exception e) {
            System.out.println("BLOCKED -> " + e.getMessage());
        }

        try {
            System.out.print("         Test 2 (Overdraft Breach): ");
            boudiChecking.withdraw(10000);
        } catch (InsufficientFundsException e) {
            System.out.println("BLOCKED -> " + e.getMessage());
        }

    }
}