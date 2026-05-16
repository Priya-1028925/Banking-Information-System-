package com.banking.service;

import com.banking.model.*;
import com.banking.repository.CustomerRepository;

/**
 * Service for managing Transaction operations
 */
public class TransactionService {
    private static TransactionService instance;
    private CustomerRepository customerRepository;

    private TransactionService() {
        this.customerRepository = CustomerRepository.getInstance();
    }

    public static TransactionService getInstance() {
        if (instance == null) {
            instance = new TransactionService();
        }
        return instance;
    }

    public boolean deposit(String customerId, String accountId, double amount) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null && account.deposit(amount)) {
                System.out.println("Deposited $" + String.format("%.2f", amount) + " to account " + accountId);
                return true;
            }
        }
        System.out.println("Deposit failed.");
        return false;
    }

    public boolean withdraw(String customerId, String accountId, double amount) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null && account.withdraw(amount)) {
                System.out.println("Withdrawn $" + String.format("%.2f", amount) + " from account " + accountId);
                return true;
            }
        }
        System.out.println("Withdrawal failed.");
        return false;
    }

    public boolean transfer(String fromCustomerId, String fromAccountId, 
                           String toCustomerId, String toAccountId, double amount) {
        Customer fromCustomer = customerRepository.getCustomer(fromCustomerId);
        Customer toCustomer = customerRepository.getCustomer(toCustomerId);
        
        if (fromCustomer != null && toCustomer != null) {
            Account fromAccount = fromCustomer.getAccount(fromAccountId);
            Account toAccount = toCustomer.getAccount(toAccountId);
            
            if (fromAccount != null && toAccount != null && fromAccount.transfer(toAccount, amount)) {
                System.out.println("Transfer of $" + String.format("%.2f", amount) + " from account " + 
                                 fromAccountId + " to account " + toAccountId + " completed successfully.");
                return true;
            }
        }
        System.out.println("Transfer failed.");
        return false;
    }

    public void viewTransactionHistory(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null) {
                account.printTransactionHistory();
            }
        }
    }

    public void viewAccountBalance(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null) {
                System.out.println("Account " + accountId + " Balance: $" + String.format("%.2f", account.getBalance()));
            }
        }
    }
}
