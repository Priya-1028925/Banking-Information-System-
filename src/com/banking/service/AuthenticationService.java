package com.banking.service;

import com.banking.model.*;
import java.util.*;

/**
 * Service for User Authentication and Authorization
 */
public class AuthenticationService {
    private static AuthenticationService instance;
    private Map<String, User> users;
    private User currentLoggedInUser;

    private AuthenticationService() {
        this.users = new HashMap<>();
        initializeDefaultUsers();
    }

    public static AuthenticationService getInstance() {
        if (instance == null) {
            instance = new AuthenticationService();
        }
        return instance;
    }

    private void initializeDefaultUsers() {
        // Add default admin user
        User admin = new User("admin", "admin123", "admin@bank.com", "ADMIN");
        users.put(admin.getUsername(), admin);
    }

    public boolean registerUser(String username, String password, String email, String role) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return false;
        }
        User newUser = new User(username, password, email, role);
        users.put(username, newUser);
        System.out.println("User " + username + " registered successfully!");
        return true;
    }

    public boolean login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.validatePassword(password) && user.getStatus().equals("ACTIVE")) {
            currentLoggedInUser = user;
            System.out.println("Login successful! Welcome " + username);
            return true;
        }
        System.out.println("Login failed! Invalid username or password.");
        return false;
    }

    public void logout() {
        if (currentLoggedInUser != null) {
            System.out.println(currentLoggedInUser.getUsername() + " logged out successfully.");
            currentLoggedInUser = null;
        }
    }

    public User getCurrentLoggedInUser() {
        return currentLoggedInUser;
    }

    public boolean isUserLoggedIn() {
        return currentLoggedInUser != null;
    }

    public boolean isAdmin() {
        return isUserLoggedIn() && currentLoggedInUser.getRole().equals("ADMIN");
    }

    public boolean isCustomer() {
        return isUserLoggedIn() && currentLoggedInUser.getRole().equals("CUSTOMER");
    }

    public User getUser(String username) {
        return users.get(username);
    }
}
