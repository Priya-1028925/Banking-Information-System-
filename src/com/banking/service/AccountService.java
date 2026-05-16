package com.banking.service;

import com.banking.model.*;
import com.banking.repository.CustomerRepository;
import java.util.*;

/**
 * Service for managing Account operations
 */
public class AccountService {
    private static AccountService instance;
    private CustomerRepository customerRepository;

    private AccountService() {
        this.customerRepository = CustomerRepository.getInstance();
    }

    public static AccountService getInstance() {
        if (instance == null) {
            instance = new AccountService();
        }
        return instance;
    }

    public Account createSavingsAccount(String customerId, double initialDeposit) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null && initialDeposit >= 100) {
            SavingsAccount account = new SavingsAccount(customerId, initialDeposit);
            customer.addAccount(account);
            System.out.println("Savings Account created successfully! Account ID: " + account.getAccountId());
            return account;
        }
        System.out.println("Failed to create Savings Account. Customer not found or minimum deposit required ($100).");
        return null;
    }

    public Account createCheckingAccount(String customerId, double initialDeposit) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null && initialDeposit >= 0) {
            CheckingAccount account = new CheckingAccount(customerId, initialDeposit);
            customer.addAccount(account);
            System.out.println("Checking Account created successfully! Account ID: " + account.getAccountId());
            return account;
        }
        System.out.println("Failed to create Checking Account. Customer not found.");
        return null;
    }

    public Account createBusinessAccount(String customerId, double initialDeposit) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null && initialDeposit >= 1000) {
            BusinessAccount account = new BusinessAccount(customerId, initialDeposit);
            customer.addAccount(account);
            System.out.println("Business Account created successfully! Account ID: " + account.getAccountId());
            return account;
        }
        System.out.println("Failed to create Business Account. Customer not found or minimum deposit required ($1000).");
        return null;
    }

    public Account getAccount(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            return customer.getAccount(accountId);
        }
        return null;
    }

    public void closeAccount(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null && account.getBalance() == 0) {
                account.setStatus("INACTIVE");
                System.out.println("Account " + accountId + " closed successfully.");
            } else {
                System.out.println("Cannot close account. Balance must be zero.");
            }
        }
    }

    public void freezeAccount(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null) {
                account.setStatus("FROZEN");
                System.out.println("Account " + accountId + " has been frozen.");
            }
        }
    }

    public void activateAccount(String customerId, String accountId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null) {
                account.setStatus("ACTIVE");
                System.out.println("Account " + accountId + " has been activated.");
            }
        }
    }

    public void printAllAccounts(String customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            customer.printAccountsSummary();
        }
    }
}
