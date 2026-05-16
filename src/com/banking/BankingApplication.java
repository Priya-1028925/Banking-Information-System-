package com.banking;

import com.banking.ui.BankingSystemUI;
import com.banking.model.*;
import com.banking.service.*;
import com.banking.repository.CustomerRepository;
import java.util.Date;

/**
 * Main Banking Application Entry Point
 */
public class BankingApplication {

    public static void main(String[] args) {
        // Initialize sample data for demonstration
        initializeSampleData();
        
        // Start the Banking System UI
        BankingSystemUI ui = new BankingSystemUI();
        ui.start();
    }

    /**
     * Initialize sample data for demonstration purposes
     */
    private static void initializeSampleData() {
        CustomerService customerService = CustomerService.getInstance();
        AccountService accountService = AccountService.getInstance();
        AuthenticationService authService = AuthenticationService.getInstance();
        
        try {
            // Create sample customers
            Customer customer1 = customerService.registerCustomer(
                "John", "Doe", "john@example.com", "555-1234", 
                "123 Main St", new Date(1990, 0, 1)
            );
            
            Customer customer2 = customerService.registerCustomer(
                "Jane", "Smith", "jane@example.com", "555-5678", 
                "456 Oak Ave", new Date(1992, 5, 15)
            );
            
            // Register customer login accounts
            authService.registerUser("john", "john123", "john@example.com", "CUSTOMER");
            authService.registerUser("jane", "jane123", "jane@example.com", "CUSTOMER");
            
            // Create accounts for customers
            if (customer1 != null) {
                accountService.createSavingsAccount(customer1.getCustomerId(), 5000);
                accountService.createCheckingAccount(customer1.getCustomerId(), 2000);
            }
            
            if (customer2 != null) {
                accountService.createSavingsAccount(customer2.getCustomerId(), 3000);
                accountService.createBusinessAccount(customer2.getCustomerId(), 10000);
            }
            
            System.out.println("\n" + "=".repeat(50));
            System.out.println("Sample data initialized successfully!");
            System.out.println("=".repeat(50));
            System.out.println("\nDefault Admin Credentials:");
            System.out.println("Username: admin");
            System.out.println("Password: admin123");
            System.out.println("\nSample Customer 1:");
            System.out.println("Username: john");
            System.out.println("Password: john123");
            System.out.println("\nSample Customer 2:");
            System.out.println("Username: jane");
            System.out.println("Password: jane123");
            System.out.println("=".repeat(50));
            
        } catch (Exception e) {
            System.out.println("Error initializing sample data: " + e.getMessage());
        }
    }
}
