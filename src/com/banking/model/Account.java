package com.banking.model;

import java.io.Serializable;
import java.util.*;

/**
 * Abstract base class for all Account types
 */
public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int accountCounter = 1000;
    
    protected String accountId;
    protected String customerId;
    protected String accountType;
    protected double balance;
    protected Date creationDate;
    protected String status; // ACTIVE, INACTIVE, FROZEN
    protected double minimumBalance;
    protected List<Transaction> transactionHistory;

    public Account(String customerId, String accountType, double initialDeposit, double minimumBalance) {
        this.accountId = accountType.substring(0, 1) + (++accountCounter);
        this.customerId = customerId;
        this.accountType = accountType;
        this.balance = initialDeposit;
        this.minimumBalance = minimumBalance;
        this.creationDate = new Date();
        this.status = "ACTIVE";
        this.transactionHistory = new ArrayList<>();
    }

    // Abstract methods
    public abstract boolean canWithdraw(double amount);
    public abstract void applyMonthlyCharges();
    public abstract void applyInterest();

    // Core methods
    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return false;
        }
        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active!");
            return false;
        }
        balance += amount;
        Transaction transaction = new Transaction(accountId, "DEPOSIT", amount, "Deposit to " + accountType, balance);
        transactionHistory.add(transaction);
        return true;
    }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        if (!canWithdraw(amount)) {
            System.out.println("Insufficient balance or withdrawal limit exceeded!");
            return false;
        }
        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active!");
            return false;
        }
        balance -= amount;
        Transaction transaction = new Transaction(accountId, "WITHDRAWAL", amount, "Withdrawal from " + accountType, balance);
        transactionHistory.add(transaction);
        return true;
    }

    public boolean transfer(Account targetAccount, double amount) {
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive!");
            return false;
        }
        if (!this.withdraw(amount)) {
            return false;
        }
        if (!targetAccount.deposit(amount)) {
            // Rollback
            this.balance += amount;
            System.out.println("Transfer failed at target account. Transaction rolled back.");
            return false;
        }
        // Log transfer in source account
        Transaction transfer = new Transaction(accountId, "TRANSFER", amount, 
                "Transfer to account " + targetAccount.getAccountId(), balance);
        return true;
    }

    public void printTransactionHistory() {
        System.out.println("\n========== Transaction History for Account " + accountId + " ==========");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
            return;
        }
        for (Transaction t : transactionHistory) {
            System.out.println(t);
        }
        System.out.println("=====================================================================");
    }

    public void printAccountDetails() {
        System.out.println("\n========== Account Details ==========");
        System.out.println("Account ID: " + accountId);
        System.out.println("Account Type: " + accountType);
        System.out.println("Customer ID: " + customerId);
        System.out.println("Current Balance: $" + String.format("%.2f", balance));
        System.out.println("Status: " + status);
        System.out.println("Creation Date: " + creationDate);
        System.out.println("Minimum Balance: $" + String.format("%.2f", minimumBalance));
        System.out.println("=====================================");
    }

    // Getters and Setters
    public String getAccountId() {
        return accountId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Date getCreationDate() {
        return creationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMinimumBalance() {
        return minimumBalance;
    }

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    public int getTransactionCount() {
        return transactionHistory.size();
    }
}
