package Ecommerce2;

import java.util.Map;

public class AuthSystem {
    private Map<String, User> users;

    public AuthSystem() {
        this.users = Storage.loadUsers();
        // ensure a default admin exists
        if (!users.containsKey("admin")) {
            users.put("admin", new User("admin", "admin123", "Admin"));
            Storage.saveUsers(users);
        }
    }

    public boolean register(String username, String password, String role) {
        if (users.containsKey(username)) {
            System.out.println("Username already exists!");
            return false;
        }
        users.put(username, new User(username, password, role));
        Storage.saveUsers(users);
        System.out.println("Registration successful for: " + username);
        return true;
    }

    public User login(String username, String password) {
        User user = users.get(username);
        if (user != null && user.checkPassword(password)) {
            System.out.println("Login successful. Welcome " + username + "!");
            return user;
        }
        System.out.println("Invalid username or password!");
        return null;
    }
}
