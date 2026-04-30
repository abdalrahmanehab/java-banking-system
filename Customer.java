import java.util.ArrayList;

public class Customer {
    private final String CustomerID;
    private final String name;
    private ArrayList<BankAccount> accounts;

    public Customer(String customerID, String name) {
        CustomerID = customerID;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public void addAccount(BankAccount account) {
        if (account != null){
            this.accounts.add(account);
        }
    }

    public double getTotalBalance() {
        double total = 0;

        for(BankAccount acc : accounts) {
            total +=  acc.getbalance();
        }

        return total;
    }

    public void printStatement(){
        System.out.println("Name is : " + name + " and the ID is : " + CustomerID);
        for(BankAccount acc : accounts) {
            System.out.println("The account Number is : " + acc.getAccountNumber() + " ans the Balance is : " + acc.getbalance());
        }
        System.out.println("Total Combined Balance: $" + getTotalBalance());
    }

    public ArrayList<BankAccount> getAccounts() {
        return accounts;
    }
}
