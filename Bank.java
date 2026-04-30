import java.util.ArrayList;

public class Bank {
    private String name;
    ArrayList<BankAccount> allAccounts;
    ArrayList<Customer> customers;

    public Bank(String name) {
        this.name = name;
        this.allAccounts = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public void registerCustomer(Customer customer) {
        if (customer != null) {
            customers.add(customer);
            allAccounts.addAll(customer.getAccounts());
        }

    }

    public BankAccount findAccount(String id) {
        for (BankAccount acc : allAccounts) {
            if (acc.getAccountNumber().equals(id)) {
                return acc;
            }
        }
        return null;
    }

    public void applyMonthlyInterest(){
        for(Customer cus : customers){
            for(BankAccount acc : cus.getAccounts()){
                double interest = acc.calculateInterest();
                if (interest > 0) {
                    acc.deposit(interest);
                }
            }
        }
    }

    public double collectTaxes (){
        double total = 0;
        for(BankAccount acc : allAccounts){
            if(acc instanceof Taxable){
                double tax = ((Taxable) acc).calculateTax();

                if(tax > 0){
                    acc.withdraw(tax);
                    total += tax;
                }
            }
        }
        return total;
    }

    public String getName (){
        return this.name;
    }


}
