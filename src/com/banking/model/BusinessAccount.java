package com.banking.model;

/**
 * Business Account - High transaction limits and maintenance fee
 */
public class BusinessAccount extends Account {
    private static final long serialVersionUID = 1L;
    
    private double dailyWithdrawalLimit; // Default $50,000
    private double maintenanceFee; // $25 per month
    private double dailyWithdrawnAmount;
    private int monthsSinceCreation;

    public BusinessAccount(String customerId, double initialDeposit) {
        super(customerId, "BusinessAccount", initialDeposit, 1000.0);
        this.dailyWithdrawalLimit = 50000.0;
        this.maintenanceFee = 25.0;
        this.dailyWithdrawnAmount = 0.0;
        this.monthsSinceCreation = 0;
    }

    @Override
    public boolean canWithdraw(double amount) {
        return (balance - amount) >= minimumBalance && 
               (dailyWithdrawnAmount + amount) <= dailyWithdrawalLimit;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        if (!canWithdraw(amount)) {
            System.out.println("Withdrawal exceeds daily limit or minimum balance requirement!");
            return false;
        }
        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active!");
            return false;
        }
        balance -= amount;
        dailyWithdrawnAmount += amount;
        Transaction transaction = new Transaction(accountId, "WITHDRAWAL", amount, 
                "Business withdrawal", balance);
        transactionHistory.add(transaction);
        return true;
    }

    @Override
    public void applyMonthlyCharges() {
        if (balance >= maintenanceFee) {
            balance -= maintenanceFee;
            monthsSinceCreation++;
            Transaction transaction = new Transaction(accountId, "MAINTENANCE_FEE", maintenanceFee, 
                    "Monthly maintenance fee", balance);
            transactionHistory.add(transaction);
            System.out.println("Maintenance fee of $" + String.format("%.2f", maintenanceFee) + 
                             " deducted from account " + accountId);
        }
        dailyWithdrawnAmount = 0.0; // Reset daily limit
    }

    @Override
    public void applyInterest() {
        // Business accounts don't earn interest
    }

    public void resetDailyLimit() {
        dailyWithdrawnAmount = 0.0;
    }

    public double getDailyWithdrawalLimit() {
        return dailyWithdrawalLimit;
    }

    public void setDailyWithdrawalLimit(double dailyWithdrawalLimit) {
        this.dailyWithdrawalLimit = dailyWithdrawalLimit;
    }

    public double getMaintenanceFee() {
        return maintenanceFee;
    }

    public void setMaintenanceFee(double maintenanceFee) {
        this.maintenanceFee = maintenanceFee;
    }

    public double getDailyWithdrawnAmount() {
        return dailyWithdrawnAmount;
    }

    public int getMonthsSinceCreation() {
        return monthsSinceCreation;
    }

    @Override
    public void printAccountDetails() {
        super.printAccountDetails();
        System.out.println("Daily Withdrawal Limit: $" + String.format("%.2f", dailyWithdrawalLimit));
        System.out.println("Monthly Maintenance Fee: $" + String.format("%.2f", maintenanceFee));
        System.out.println("Daily Withdrawn Amount: $" + String.format("%.2f", dailyWithdrawnAmount));
        System.out.println("Months Since Creation: " + monthsSinceCreation);
        System.out.println("=====================================");
    }
}
