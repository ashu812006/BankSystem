// INHERITANCE - CurrentAccount also extends Account
public class CurrentAccount extends Account {

    private double overdraftLimit;

    // Constructor
    public CurrentAccount(String accountHolder, String accountNumber,
                          double initialBalance, double overdraftLimit) {
        super(accountHolder, accountNumber, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    // POLYMORPHISM - completely different withdraw rules
    @Override
    public void withdraw(double amount) {
        if (amount > getBalance() + overdraftLimit) {
            System.out.println("Exceeds overdraft limit!");
            return;
        }
        setBalance(getBalance() - amount);
        System.out.println("Withdrawn: " + amount);
        
        if (getBalance() < 0) {
            System.out.println("Warning: Account is in overdraft!");
        }
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Account Type: Current");
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}