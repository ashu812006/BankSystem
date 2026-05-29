// Abstract class - demonstrates ABSTRACTION
public abstract class Account {
    
    private String accountHolder;  // private = ENCAPSULATION
    private double balance;
    private String accountNumber;

    // Constructor
    public Account(String accountHolder, String accountNumber, double initialBalance) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
    }

    // Getters - controlled access to private data
    public String getAccountHolder() { return accountHolder; }
    public String getAccountNumber() { return accountNumber; }
    public double getBalance() { return balance; }

    // Deposit method
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    // Protected so child classes can use it
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    // Abstract method - ABSTRACTION
    // Every account type MUST implement this differently
    public abstract void withdraw(double amount);

    // Display info
    public void displayInfo() {
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}