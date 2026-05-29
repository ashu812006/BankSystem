// INHERITANCE - SavingsAccount extends Account
public class SavingsAccount extends Account {

    private double interestRate;
    private int withdrawalLimit;
    private int withdrawalsThisMonth;

    // Constructor
    public SavingsAccount(String accountHolder, String accountNumber, 
                          double initialBalance, double interestRate) {
        super(accountHolder, accountNumber, initialBalance); // calls Account constructor
        this.interestRate = interestRate;
        this.withdrawalLimit = 3;
        this.withdrawalsThisMonth = 0;
    }

    // POLYMORPHISM - our own version of withdraw
    @Override
    public void withdraw(double amount) {
        if (withdrawalsThisMonth >= withdrawalLimit) {
            System.out.println("Withdrawal limit reached for this month!");
            return;
        }
        if (amount > getBalance()) {
            System.out.println("Insufficient funds!");
            return;
        }
        setBalance(getBalance() - amount);
        withdrawalsThisMonth++;
        System.out.println("Withdrawn: " + amount);
    }

    // Add interest
    public void addInterest() {
        double interest = getBalance() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest added: " + interest);
    }

    @Override
    public void displayInfo() {
        super.displayInfo(); // calls parent displayInfo
        System.out.println("Account Type: Savings");
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println("Withdrawals this month: " + withdrawalsThisMonth + "/" + withdrawalLimit);
    }
}