import java.util.Scanner;
class SavingsAccount {
    private int accountNumber;
    private double balance;
    private static double annualInterestRate = 6.0;
    SavingsAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber; this.balance = balance;
    }
    static void setAnnualInterestRate(double rate) {
        if (rate >= 0) annualInterestRate = rate;
        else System.out.println("Interest rate cannot be negative.");
    }
    static double calculateInterest(double balance) {
        return balance * annualInterestRate / 100.0;
    }
    void display() {
        System.out.println("Account: " + accountNumber + ", Balance: " + balance
                + ", Interest at " + annualInterestRate + "%: " + calculateInterest(balance));
    }
}
public class Q2BankAccountManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first account number and balance: ");
        SavingsAccount a = new SavingsAccount(sc.nextInt(), sc.nextDouble());
        System.out.print("Enter second account number and balance: ");
        SavingsAccount b = new SavingsAccount(sc.nextInt(), sc.nextDouble());
        System.out.println("Before rate revision:"); a.display(); b.display();
        System.out.print("Enter revised annual interest rate: ");
        SavingsAccount.setAnnualInterestRate(sc.nextDouble());
        System.out.println("After rate revision:"); a.display(); b.display();
        System.out.print("Enter new account number and balance: ");
        SavingsAccount c = new SavingsAccount(sc.nextInt(), sc.nextDouble()); c.display();
        System.out.print("Enter balance for static interest calculation: ");
        System.out.println("Interest: " + SavingsAccount.calculateInterest(sc.nextDouble()));
        sc.close();
    }
}
