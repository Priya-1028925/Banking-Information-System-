package com.banking.model;

/**
 * Savings Account - Earns interest on balance
 */
public class SavingsAccount extends Account {
    private static final long serialVersionUID = 1L;
    
    private double interestRate; // Default 2% per annum
    private int monthsActive;

    public SavingsAccount(String customerId, double initialDeposit) {
        super(customerId, "SavingsAccount", initialDeposit, 100.0);
        this.interestRate = 0.02; // 2% per annum
        this.monthsActive = 0;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (balance - amount) >= minimumBalance;
    }

    @Override
    public void applyMonthlyCharges() {
        // Savings accounts have no monthly charges
    }

    @Override
    public void applyInterest() {
        double monthlyInterest = (balance * interestRate) / 12;
        balance += monthlyInterest;
        monthsActive++;
        Transaction transaction = new Transaction(accountId, "INTEREST", monthlyInterest, 
                "Monthly interest credited", balance);
        transactionHistory.add(transaction);
        System.out.println("Interest of $" + String.format("%.2f", monthlyInterest) + " credited to account " + accountId);
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getMonthsActive() {
        return monthsActive;
    }

    @Override
    public void printAccountDetails() {
        super.printAccountDetails();
        System.out.println("Interest Rate: " + (interestRate * 100) + "% per annum");
        System.out.println("Months Active: " + monthsActive);
        System.out.println("=====================================");
    }
}
