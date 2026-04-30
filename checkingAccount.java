public class checkingAccount extends BankAccount implements Transferable , Taxable{
    private double overdraftLimit;
    private double transactionFee;

    public checkingAccount(String accountNumber, double balance, Customer owner, double overdraftLimit, double transactionFee) {
        super(accountNumber, balance, owner);
        this.overdraftLimit = overdraftLimit;
        this.transactionFee = transactionFee;
    }

    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public void withdraw(double amount) {
        if(amount + transactionFee >= getbalance()+overdraftLimit){
            throw new InsufficientFundsException(amount + transactionFee , getbalance());
        }
        setBalance(getbalance() - (amount + transactionFee));
    }

    @Override
    public void transfer(BankAccount account, double amount) {
        this.withdraw(amount);
        account.deposit(amount);
    }

    @Override
    public double calculateTax() {
        return calculateInterest() * 0.15;
    }
}
