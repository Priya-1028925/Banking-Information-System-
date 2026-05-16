package com.banking.ui;

import com.banking.model.*;
import com.banking.service.*;
import com.banking.repository.CustomerRepository;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * User Interface for Banking System
 */
public class BankingSystemUI {
    private Scanner scanner;
    private AuthenticationService authService;
    private CustomerService customerService;
    private AccountService accountService;
    private TransactionService transactionService;

    public BankingSystemUI() {
        this.scanner = new Scanner(System.in);
        this.authService = AuthenticationService.getInstance();
        this.customerService = CustomerService.getInstance();
        this.accountService = AccountService.getInstance();
        this.transactionService = TransactionService.getInstance();
    }

    public void start() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("   Welcome to Banking Information System");
        System.out.println("=".repeat(50));

        while (true) {
            if (!authService.isUserLoggedIn()) {
                showLoginMenu();
            } else {
                if (authService.isAdmin()) {
                    showAdminMenu();
                } else {
                    showCustomerMenu();
                }
            }
        }
    }

    private void showLoginMenu() {
        System.out.println("\n========== Login Menu ==========");
        System.out.println("1. Login");
        System.out.println("2. Register Customer");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                registerCustomer();
                break;
            case 3:
                System.out.println("Thank you for using Banking System. Goodbye!");
                System.exit(0);
            default:
                System.out.println("Invalid option!");
        }
    }

    private void login() {
        System.out.print("\nEnter username: ");
        String username = scanner.nextLine().trim();
        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();
        
        authService.login(username, password);
    }

    private void registerCustomer() {
        System.out.print("\nEnter first name: ");
        String firstName = scanner.nextLine().trim();
        System.out.print("Enter last name: ");
        String lastName = scanner.nextLine().trim();
        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Enter phone: ");
        String phone = scanner.nextLine().trim();
        System.out.print("Enter address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Enter date of birth (dd-MM-yyyy): ");
        
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            Date dob = sdf.parse(scanner.nextLine().trim());
            Customer customer = customerService.registerCustomer(firstName, lastName, email, phone, address, dob);
            
            if (customer != null) {
                System.out.print("Create login account? (yes/no): ");
                if (scanner.nextLine().trim().equalsIgnoreCase("yes")) {
                    System.out.print("Enter username: ");
                    String username = scanner.nextLine().trim();
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine().trim();
                    authService.registerUser(username, password, email, "CUSTOMER");
                }
            }
        } catch (Exception e) {
            System.out.println("Invalid date format!");
        }
    }

    private void showAdminMenu() {
        System.out.println("\n========== Admin Menu ==========");
        System.out.println("1. View All Customers");
        System.out.println("2. View Customer Details");
        System.out.println("3. View All Accounts");
        System.out.println("4. System Statistics");
        System.out.println("5. Logout");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                customerService.printAllCustomers();
                break;
            case 2:
                viewCustomerDetails();
                break;
            case 3:
                viewAllAccounts();
                break;
            case 4:
                showSystemStatistics();
                break;
            case 5:
                authService.logout();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void showCustomerMenu() {
        System.out.println("\n========== Customer Menu ==========");
        System.out.println("1. View My Profile");
        System.out.println("2. Create New Account");
        System.out.println("3. View Accounts");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer");
        System.out.println("7. View Transaction History");
        System.out.println("8. Apply Monthly Interest/Charges");
        System.out.println("9. Logout");
        System.out.print("Choose option: ");
        
        int choice = getIntInput();
        
        switch (choice) {
            case 1:
                viewProfile();
                break;
            case 2:
                createAccount();
                break;
            case 3:
                viewMyAccounts();
                break;
            case 4:
                deposit();
                break;
            case 5:
                withdraw();
                break;
            case 6:
                transfer();
                break;
            case 7:
                viewTransactionHistory();
                break;
            case 8:
                applyMonthlyCharges();
                break;
            case 9:
                authService.logout();
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void viewCustomerDetails() {
        System.out.print("Enter customer ID: ");
        String customerId = scanner.nextLine().trim();
        customerService.viewCustomerDetails(customerId);
    }

    private void viewAllAccounts() {
        System.out.println("\n========== All Accounts ==========");
        List<Customer> customers = customerService.getAllCustomers();
        for (Customer customer : customers) {
            customer.printAccountsSummary();
        }
    }

    private void showSystemStatistics() {
        System.out.println("\n========== System Statistics ==========");
        System.out.println("Total Customers: " + customerService.getTotalCustomers());
        
        int totalAccounts = 0;
        double totalBalance = 0;
        
        for (Customer customer : customerService.getAllCustomers()) {
            totalAccounts += customer.getAccountCount();
            totalBalance += customer.getTotalBalance();
        }
        
        System.out.println("Total Accounts: " + totalAccounts);
        System.out.println("Total Balance in System: $" + String.format("%.2f", totalBalance));
        System.out.println("=====================================");
    }

    private void viewProfile() {
        User user = authService.getCurrentLoggedInUser();
        if (user != null && user.getLinkedCustomerId() != null) {
            customerService.viewCustomerDetails(user.getLinkedCustomerId());
        } else {
            System.out.println("No customer profile linked to this account.");
        }
    }

    private void createAccount() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String customerId = user.getLinkedCustomerId();
        System.out.println("\n========== Create New Account ==========");
        System.out.println("1. Savings Account (Minimum: $100)");
        System.out.println("2. Checking Account (No Minimum)");
        System.out.println("3. Business Account (Minimum: $1000)");
        System.out.print("Choose account type: ");
        
        int choice = getIntInput();
        System.out.print("Enter initial deposit: $");
        double deposit = getDoubleInput();
        
        switch (choice) {
            case 1:
                accountService.createSavingsAccount(customerId, deposit);
                break;
            case 2:
                accountService.createCheckingAccount(customerId, deposit);
                break;
            case 3:
                accountService.createBusinessAccount(customerId, deposit);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void viewMyAccounts() {
        User user = authService.getCurrentLoggedInUser();
        if (user != null && user.getLinkedCustomerId() != null) {
            accountService.printAllAccounts(user.getLinkedCustomerId());
        }
    }

    private void deposit() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String customerId = user.getLinkedCustomerId();
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();
        System.out.print("Enter deposit amount: $");
        double amount = getDoubleInput();
        
        transactionService.deposit(customerId, accountId, amount);
    }

    private void withdraw() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String customerId = user.getLinkedCustomerId();
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();
        System.out.print("Enter withdrawal amount: $");
        double amount = getDoubleInput();
        
        transactionService.withdraw(customerId, accountId, amount);
    }

    private void transfer() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String fromCustomerId = user.getLinkedCustomerId();
        System.out.print("Enter your account ID (from): ");
        String fromAccountId = scanner.nextLine().trim();
        System.out.print("Enter recipient customer ID: ");
        String toCustomerId = scanner.nextLine().trim();
        System.out.print("Enter recipient account ID (to): ");
        String toAccountId = scanner.nextLine().trim();
        System.out.print("Enter transfer amount: $");
        double amount = getDoubleInput();
        
        transactionService.transfer(fromCustomerId, fromAccountId, toCustomerId, toAccountId, amount);
    }

    private void viewTransactionHistory() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String customerId = user.getLinkedCustomerId();
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();
        transactionService.viewTransactionHistory(customerId, accountId);
    }

    private void applyMonthlyCharges() {
        User user = authService.getCurrentLoggedInUser();
        if (user == null || user.getLinkedCustomerId() == null) {
            System.out.println("You need to have a customer profile first!");
            return;
        }
        
        String customerId = user.getLinkedCustomerId();
        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine().trim();
        
        Customer customer = customerService.getCustomer(customerId);
        if (customer != null) {
            Account account = customer.getAccount(accountId);
            if (account != null) {
                if (account instanceof SavingsAccount) {
                    ((SavingsAccount) account).applyInterest();
                } else if (account instanceof BusinessAccount) {
                    ((BusinessAccount) account).applyMonthlyCharges();
                } else {
                    System.out.println("No monthly charges/interest for this account type.");
                }
            }
        }
    }

    private int getIntInput() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a number.");
            return -1;
        }
    }

    private double getDoubleInput() {
        try {
            return Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input! Please enter a valid number.");
            return -1;
        }
    }
}
