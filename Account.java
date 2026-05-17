public class Account {

    protected Customer customer;
    protected double balance;

    public Account(Customer customer, double balance) {
        this.customer = customer;
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    public void showDetails() {
        customer.showCustomer();
        System.out.println("Balance: " + balance);
    }
}