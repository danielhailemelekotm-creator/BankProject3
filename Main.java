public class Main {

    public static void main(String[] args) {

        Customer c1 = new Customer("Daniel");

        // 🔥 Runtime Polymorphism (Upcasting)
        Account acc1 = new FixedDepositAccount(c1, 5000, 3);
        acc1.deposit(1000);
        acc1.showDetails();

        System.out.println("----------------");

        Account acc2 = new SalaryAccount(c1, 3000, "Tech Company");
        acc2.showDetails();

        System.out.println("----------------");

        SalaryAccount.bankMessage();

        BankInfo.info();
    }
}