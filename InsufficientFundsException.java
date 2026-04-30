public class InsufficientFundsException extends RuntimeException {
    private double requiredBalance;
    private double currentBalance;

    public InsufficientFundsException(double requiredBalance , double currentBalance ) {
        super("Transaction Denied: You tried to withdraw $" + requiredBalance + ", but your balance is only $" + currentBalance);
        this.requiredBalance = requiredBalance;
        this.currentBalance = currentBalance;
    }


}
