public class FixedDepositAccount extends BankAccount implements Taxable{
    private int termMonths;
    private double interestRate;
    private boolean isMatured;

    public FixedDepositAccount(String accountNumber, double balance, Customer owner, int termMonths , double interestRate) {
        super(accountNumber, balance, owner);
        this.termMonths = termMonths;
        this.interestRate = interestRate;
        isMatured = false;
    }

    @Override
    public void withdraw(double amount) {
        if(isMatured){
            super.withdraw(amount);
        }
        else{
            throw new IllegalStateException("You can not do the process the account is not matured");
        }
    }

    public void reachMaturity () {
        isMatured = true;
    }

    @Override
    public double calculateInterest() {
        return getbalance() * interestRate *1.5;
    }

    @Override
    public double calculateTax() {
        return calculateInterest() * 0.15;
    }
}
