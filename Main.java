public class Main {
    public static void main(String[] args) {
        
        System.out.println("===== BANK SYSTEM =====\n");

        SavingsAccount savings = new SavingsAccount("Ashish Kumar", "SAV001", 10000, 4.5);
        CurrentAccount current = new CurrentAccount("Ashish Kumar", "CUR001", 5000, 2000);

        System.out.println("--- Savings Account ---");
        savings.displayInfo();
        System.out.println();
        savings.deposit(2000);
        savings.withdraw(1000);
        savings.withdraw(1000);
        savings.withdraw(1000);
        savings.withdraw(1000);
        savings.addInterest();
        System.out.println();
        savings.displayInfo();

        System.out.println("\n--- Current Account ---");
        current.displayInfo();
        System.out.println();
        current.withdraw(6000);
        current.withdraw(2000);
        System.out.println();
        current.displayInfo();
    }
}