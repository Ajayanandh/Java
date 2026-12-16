import java.util.Scanner;

class BankAccount {
    protected String accountNumber;
    protected String holderName;
    protected double balance;

    BankAccount(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    BankAccount(BankAccount other) {
        this(other.accountNumber, other.holderName, other.balance);
    }

    void display() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;
    private double minimumBalance;

    SavingsAccount(BankAccount other, double interestRate, double minimumBalance) {
        super(other); // Copy the existing account's details.
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < minimumBalance) {
            System.out.println("Withdrawal rejected: minimum balance rule.");
            return false;
        }
        balance -= amount;
        System.out.println("Withdrawal successful.");
        return true;
    }

    void creditInterest() {
        double interest = balance * interestRate / 100.0;
        balance += interest;
        System.out.println("Interest credited: " + interest);
    }

    @Override
    void display() {
        super.display();
        System.out.println("Interest rate: " + interestRate + "%");
        System.out.println("Minimum balance: " + minimumBalance);
    }
}

public class Q2BankAccountUpgrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter account number, holder name and balance: ");
        BankAccount oldAccount = new BankAccount(sc.next(), sc.next(), sc.nextDouble());

        System.out.print("Enter interest rate and minimum balance: ");
        SavingsAccount savings = new SavingsAccount(oldAccount, sc.nextDouble(), sc.nextDouble());

        System.out.print("Enter amount for successful withdrawal: ");
        savings.withdraw(sc.nextDouble());
        System.out.print("Enter amount for another withdrawal (may be rejected): ");
        savings.withdraw(sc.nextDouble());

        savings.creditInterest();
        System.out.println("\\nSavings account details:");
        savings.display();
        sc.close();
    }
}
