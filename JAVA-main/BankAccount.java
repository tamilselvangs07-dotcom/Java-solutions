class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

    void showAccount() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Holder name: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    double interestRate;
    double minimumBalance;

    void withdraw(double amount) {
        // Check the balance that would remain after withdrawal
        if (balance - amount >= minimumBalance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Withdrawal rejected: minimum balance must be kept.");
        }
    }

    void creditInterest() {
        double interest = balance * interestRate / 100;
        balance = balance + interest;
        System.out.println("Interest credited: " + interest);
    }
}

public class Main {
    public static void main(String[] args) {
        // Create an existing bank account
        BankAccount oldAccount = new BankAccount();
        oldAccount.accountNumber = 12345;
        oldAccount.holderName = "Anita";
        oldAccount.balance = 10000;

        // Create a savings account with the same account details
        SavingsAccount savings = new SavingsAccount();
        savings.accountNumber = oldAccount.accountNumber;
        savings.holderName = oldAccount.holderName;
        savings.balance = oldAccount.balance;

        // Add savings account rules
        savings.interestRate = 5;
        savings.minimumBalance = 2000;

        // This succeeds: balance becomes 7000
        savings.withdraw(3000);

        // This is rejected: it would leave less than 2000
        savings.withdraw(6000);

        // Add 5% interest to the remaining balance
        savings.creditInterest();

        System.out.println("\nFinal savings account details:");
        savings.showAccount();
    }
}