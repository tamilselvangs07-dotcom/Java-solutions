class SavingsAccount {
    int accountNumber;
    double balance;
    static double annualInterestRate = 6.0;

    SavingsAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    static void setAnnualInterestRate(double newRate) {
        annualInterestRate = newRate;
    }

    static double calculateInterest(SavingsAccount account) {
        return (account.balance * annualInterestRate) / 100.0;
    }

    void displayDetails() {
        double interest = calculateInterest(this);
        System.out.println("Account No: " + accountNumber + ", Balance: Rs. " + balance + ", Annual Interest (" + annualInterestRate + "%): Rs. " + interest);
    }
}

public class BankSystem {
    public static void main(String[] args) {
        SavingsAccount a1 = new SavingsAccount(1001, 10000);
        SavingsAccount a2 = new SavingsAccount(1002, 25000);

        System.out.println("--- At 6.0% Interest Rate ---");
        a1.displayDetails();
        a2.displayDetails();

        SavingsAccount.setAnnualInterestRate(7.5);
        SavingsAccount a3 = new SavingsAccount(1003, 50000);

        System.out.println("\n--- After Revising Interest Rate to 7.5% ---");
        a1.displayDetails();
        a2.displayDetails();
        a3.displayDetails();

        System.out.println("\nDirect Interest Calculation for Account 1001: Rs. " + SavingsAccount.calculateInterest(a1));
    }
}