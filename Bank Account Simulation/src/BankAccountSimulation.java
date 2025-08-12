import java.util.ArrayList;
import java.util.List;

public class BankAccountSimulation {
    private String accountHolder;
    private String accountNumber;
    private double balance;
    private List<String> transactionHistory;

    public BankAccountSimulation(String accountHolder, String accountNumber) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
        System.out.println("Hello " + accountHolder + ", your account (" + accountNumber + ") is now active.");
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be greater than zero.");
            return;
        }

        balance += amount;
        transactionHistory.add("Deposited ₹" + amount);
        System.out.println("₹" + amount + " deposited successfully.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be greater than zero.");
            return;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance. You currently have ₹" + balance);
            return;
        }

        balance -= amount;
        transactionHistory.add("Withdrew ₹" + amount);
        System.out.println("₹" + amount + " withdrawn successfully.");
    }

    public void printTransactionHistory() {
        System.out.println("\nTransaction history for " + accountHolder + ":");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions recorded yet.");
        } else {
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }

    public double getBalance() {
        return balance;
    }

    public void displayAccountInfo() {
        System.out.println("\nAccount Details:");
        System.out.println("Name: " + accountHolder);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₹" + balance);
    }

    public static void main(String[] args) {
        BankAccountSimulation myAccount = new BankAccountSimulation("Amit Sharma", "IND123456789");

        myAccount.deposit(5000);
        myAccount.withdraw(1500);
        myAccount.deposit(2000);
        myAccount.withdraw(7000);

        myAccount.displayAccountInfo();
        myAccount.printTransactionHistory();
    }
}