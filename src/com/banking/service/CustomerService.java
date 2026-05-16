package com.banking.service;

import com.banking.model.*;
import com.banking.repository.CustomerRepository;
import java.util.*;

/**
 * Service for managing Customer operations
 */
public class CustomerService {
    private static CustomerService instance;
    private CustomerRepository customerRepository;

    private CustomerService() {
        this.customerRepository = CustomerRepository.getInstance();
    }

    public static CustomerService getInstance() {
        if (instance == null) {
            instance = new CustomerService();
        }
        return instance;
    }

    public Customer registerCustomer(String firstName, String lastName, String email, 
                                    String phone, String address, Date dateOfBirth) {
        // Check if customer already exists
        if (customerRepository.getCustomerByEmail(email) != null) {
            System.out.println("Customer with this email already exists!");
            return null;
        }
        
        Customer customer = new Customer(firstName, lastName, email, phone, address, dateOfBirth);
        customerRepository.addCustomer(customer);
        System.out.println("Customer registered successfully! Customer ID: " + customer.getCustomerId());
        return customer;
    }

    public Customer getCustomer(String customerId) {
        return customerRepository.getCustomer(customerId);
    }

    public void updateCustomer(String customerId, String firstName, String lastName, 
                              String phone, String address) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            if (firstName != null) customer.setFirstName(firstName);
            if (lastName != null) customer.setLastName(lastName);
            if (phone != null) customer.setPhone(phone);
            if (address != null) customer.setAddress(address);
            System.out.println("Customer information updated successfully.");
        }
    }

    public void deactivateCustomer(String customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            customer.setStatus("INACTIVE");
            System.out.println("Customer " + customerId + " has been deactivated.");
        }
    }

    public void activateCustomer(String customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            customer.setStatus("ACTIVE");
            System.out.println("Customer " + customerId + " has been activated.");
        }
    }

    public void viewCustomerDetails(String customerId) {
        Customer customer = customerRepository.getCustomer(customerId);
        if (customer != null) {
            customer.printCustomerDetails();
        } else {
            System.out.println("Customer not found.");
        }
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.getAllCustomers();
    }

    public int getTotalCustomers() {
        return customerRepository.getTotalCustomers();
    }

    public void printAllCustomers() {
        List<Customer> customers = getAllCustomers();
        System.out.println("\n========== All Customers (Total: " + getTotalCustomers() + ") ==========");
        if (customers.isEmpty()) {
            System.out.println("No customers found.");
            return;
        }
        for (Customer customer : customers) {
            System.out.println(customer);
        }
        System.out.println("=====================================================");
    }
}
