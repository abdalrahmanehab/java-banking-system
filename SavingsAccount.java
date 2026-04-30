public class SavingsAccount extends BankAccount implements Transferable, Taxable{
    private double interestRate ;
    private int withdrawalsCount;
    final int MAX_WITHDRAWALS = 6 ;

    public SavingsAccount(String accountNumber, double balance, Customer owner, double interestRate, int withdrawalsCount) {
        super(accountNumber, balance, owner);
        this.interestRate = interestRate;
    }

    public double calculateInterest(){
        return getbalance() * interestRate ;
    }


    @Override
    public void withdraw (double amount) {
        if (withdrawalsCount >= MAX_WITHDRAWALS){
            throw new IllegalStateException("Withdrawal limit reached: Max " + MAX_WITHDRAWALS);
        }
        super.withdraw(amount);
        withdrawalsCount++;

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
