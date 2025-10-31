package Ecommerce2;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;

    private String username;
    private String passwordHash; // hashed password
    private String role; // "Admin" or "Customer"

    public User(String username, String plainPassword, String role) {
        this.username = username;
        this.passwordHash = SecurityUtil.hashPassword(plainPassword);
        this.role = role;
    }

    public String getUsername() { return username; }
    public String getRole() { return role; }

    public boolean checkPassword(String plainPassword) {
        return SecurityUtil.hashPassword(plainPassword).equals(passwordHash);
    }

    @Override
    public String toString() {
        return username + " (" + role + ")";
    }
}

