package com.banking.model;

import java.io.Serializable;
import java.util.Date;

/**
 * Represents a Transaction in the Banking System
 */
public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int transactionCounter = 1000;
    
    private String transactionId;
    private String accountId;
    private String type; // DEPOSIT, WITHDRAWAL, TRANSFER
    private double amount;
    private Date transactionDate;
    private String description;
    private double balanceAfter;
    private String status; // SUCCESS, FAILED, PENDING

    public Transaction(String accountId, String type, double amount, String description, double balanceAfter) {
        this.transactionId = "TXN" + (++transactionCounter);
        this.accountId = accountId;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.transactionDate = new Date();
        this.balanceAfter = balanceAfter;
        this.status = "SUCCESS";
    }

    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountId() {
        return accountId;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public String getDescription() {
        return description;
    }

    public double getBalanceAfter() {
        return balanceAfter;
    }

    public void setBalanceAfter(double balanceAfter) {
        this.balanceAfter = balanceAfter;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId='" + transactionId + '\'' +
                ", type='" + type + '\'' +
                ", amount=" + amount +
                ", date=" + transactionDate +
                ", description='" + description + '\'' +
                ", balanceAfter=" + balanceAfter +
                ", status='" + status + '\'' +
                '}';
    }
}
