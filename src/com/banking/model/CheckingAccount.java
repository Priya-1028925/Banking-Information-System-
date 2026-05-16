package com.banking.model;

/**
 * Checking Account - Allows overdraft protection
 */
public class CheckingAccount extends Account {
    private static final long serialVersionUID = 1L;
    
    private double overdraftLimit; // Default -$500
    private double transactionFee; // $1 per transaction
    private int transactionCount;

    public CheckingAccount(String customerId, double initialDeposit) {
        super(customerId, "CheckingAccount", initialDeposit, 0.0);
        this.overdraftLimit = -500.0;
        this.transactionFee = 1.0;
        this.transactionCount = 0;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (balance - amount) >= overdraftLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        if (!canWithdraw(amount)) {
            System.out.println("Withdrawal exceeds overdraft limit!");
            return false;
        }
        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active!");
            return false;
        }
        balance -= (amount + transactionFee);
        transactionCount++;
        Transaction transaction = new Transaction(accountId, "WITHDRAWAL", amount, 
                "Withdrawal (Fee: $" + String.format("%.2f", transactionFee) + ")", balance);
        transactionHistory.add(transaction);
        return true;
    }

    @Override
    public void applyMonthlyCharges() {
        // No monthly charges for checking account
    }

    @Override
    public void applyInterest() {
        // Checking accounts don't earn interest
    }

    public boolean isOverdrawn() {
        return balance < 0;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public double getTransactionFee() {
        return transactionFee;
    }

    public void setTransactionFee(double transactionFee) {
        this.transactionFee = transactionFee;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    @Override
    public void printAccountDetails() {
        super.printAccountDetails();
        System.out.println("Overdraft Limit: $" + String.format("%.2f", overdraftLimit));
        System.out.println("Transaction Fee: $" + String.format("%.2f", transactionFee));
        System.out.println("Overdrawn: " + (isOverdrawn() ? "YES" : "NO"));
        System.out.println("=====================================");
    }
}
