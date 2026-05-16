package com.banking.model;

import java.io.Serializable;
import java.util.*;

/**
 * Represents a Customer in the Banking System
 */
public class Customer implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int customerCounter = 5000;
    
    private String customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String address;
    private Date dateOfBirth;
    private Date registrationDate;
    private Map<String, Account> accounts;
    private String status; // ACTIVE, INACTIVE

    public Customer(String firstName, String lastName, String email, String phone, 
                   String address, Date dateOfBirth) {
        this.customerId = "CUST" + (++customerCounter);
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.dateOfBirth = dateOfBirth;
        this.registrationDate = new Date();
        this.accounts = new LinkedHashMap<>();
        this.status = "ACTIVE";
    }

    public void addAccount(Account account) {
        if (account != null) {
            accounts.put(account.getAccountId(), account);
        }
    }

    public Account getAccount(String accountId) {
        return accounts.get(accountId);
    }

    public void removeAccount(String accountId) {
        accounts.remove(accountId);
    }

    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }

    public int getAccountCount() {
        return accounts.size();
    }

    public double getTotalBalance() {
        return accounts.values().stream()
                .mapToDouble(Account::getBalance)
                .sum();
    }

    public void printCustomerDetails() {
        System.out.println("\n========== Customer Details ==========");
        System.out.println("Customer ID: " + customerId);
        System.out.println("Name: " + firstName + " " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Registration Date: " + registrationDate);
        System.out.println("Status: " + status);
        System.out.println("Number of Accounts: " + getAccountCount());
        System.out.println("Total Balance: $" + String.format("%.2f", getTotalBalance()));
        System.out.println("=====================================");
    }

    public void printAccountsSummary() {
        System.out.println("\n========== Accounts Summary for " + firstName + " " + lastName + " ==========");
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account account : accounts.values()) {
            System.out.println("Account ID: " + account.getAccountId() + 
                             " | Type: " + account.getAccountType() + 
                             " | Balance: $" + String.format("%.2f", account.getBalance()) +
                             " | Status: " + account.getStatus());
        }
        System.out.println("==========================================================");
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public Date getRegistrationDate() {
        return registrationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId='" + customerId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
