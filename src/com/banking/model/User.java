package com.banking.model;

import java.io.Serializable;

/**
 * Represents a User (Admin/Customer) in the Banking System
 */
public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String userId;
    private String username;
    private String password; // In real system, this should be encrypted
    private String email;
    private String role; // ADMIN, CUSTOMER
    private String status; // ACTIVE, INACTIVE
    private String linkedCustomerId;

    public User(String username, String password, String email, String role) {
        this.userId = role + "_" + System.currentTimeMillis();
        this.username = username;
        this.password = encryptPassword(password);
        this.email = email;
        this.role = role;
        this.status = "ACTIVE";
    }

    /**
     * Simple password encryption (for demonstration only)
     * In production, use bcrypt or similar
     */
    private String encryptPassword(String password) {
        // Simple MD5-like hash for demo purposes
        return password != null ? password.hashCode() + "" : "";
    }

    public boolean validatePassword(String inputPassword) {
        return encryptPassword(inputPassword).equals(this.password);
    }

    // Getters and Setters
    public String getUserId() {
        return userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLinkedCustomerId() {
        return linkedCustomerId;
    }

    public void setLinkedCustomerId(String linkedCustomerId) {
        this.linkedCustomerId = linkedCustomerId;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
