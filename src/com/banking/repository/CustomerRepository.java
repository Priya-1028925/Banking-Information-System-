package com.banking.repository;

import com.banking.model.Customer;
import java.util.*;

/**
 * Repository for managing Customer data
 * Singleton pattern - only one instance
 */
public class CustomerRepository {
    private static CustomerRepository instance;
    private Map<String, Customer> customers;

    private CustomerRepository() {
        this.customers = new HashMap<>();
    }

    public static CustomerRepository getInstance() {
        if (instance == null) {
            instance = new CustomerRepository();
        }
        return instance;
    }

    public void addCustomer(Customer customer) {
        if (customer != null && !customers.containsKey(customer.getCustomerId())) {
            customers.put(customer.getCustomerId(), customer);
        }
    }

    public Customer getCustomer(String customerId) {
        return customers.get(customerId);
    }

    public Customer getCustomerByEmail(String email) {
        return customers.values().stream()
                .filter(c -> c.getEmail().equalsIgnoreCase(email))
                .findFirst()
                .orElse(null);
    }

    public boolean removeCustomer(String customerId) {
        return customers.remove(customerId) != null;
    }

    public List<Customer> getAllCustomers() {
        return new ArrayList<>(customers.values());
    }

    public int getTotalCustomers() {
        return customers.size();
    }

    public boolean customerExists(String customerId) {
        return customers.containsKey(customerId);
    }

    public void clear() {
        customers.clear();
    }
}
