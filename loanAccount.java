public class loanAccount extends BankAccount{
    private double interestRate;
    private double principal;

    public loanAccount(String accountNumber, double balance, Customer owner, double interestRate, double principal) {
        super(accountNumber, balance, owner);
        this.interestRate = interestRate;
        this.principal = principal;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0){
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }

        principal -= amount;
        setBalance(principal);
        if (principal < 0){
            double restMoney = Math.abs(principal);
            principal = 0; // loan repayment done
            System.out.println("Load fully repaid and here is the rest of your money : " + restMoney);
            setBalance(restMoney);
        }

    }

    @Override
    public void withdraw(double amount) {
        throw new UnsupportedOperationException("Withdrawals are not allowed from a Loan Account.");
    }



    @Override
    public double calculateInterest() {
        return Math.abs(getbalance()) * interestRate;
    }
}
