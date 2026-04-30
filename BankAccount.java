public abstract class BankAccount {
    private final String accountNumber ;
    private double balance;
    private final Customer owner;

    public BankAccount(String accountNumber, double balance, Customer owner) {
        if(balance < 0){
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.owner = owner;
    }

    void setBalance (double balance) {
        this.balance = balance;
    }

    public void deposit (double amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
    }

    public void withdraw (double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            // This stays red until we build the Exception class next!
            throw new InsufficientFundsException(amount, balance);
        }
        balance -= amount;
    }

    public abstract double calculateInterest();


    public String getAccountNumber() {
        return accountNumber;
    }

    public double getbalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }
}
