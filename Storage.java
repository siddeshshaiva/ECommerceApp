package Ecommerce2;

import java.io.*;
import java.util.*;

public class Storage {
    private static final String USERS_FILE = "users.dat";
    private static final String PRODUCTS_FILE = "products.dat";
    private static final String ORDERS_FILE = "orders.dat";

    @SuppressWarnings("unchecked")
    public static Map<String, User> loadUsers() {
        File f = new File(USERS_FILE);
        if (!f.exists()) return new HashMap<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (Map<String, User>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Failed to load users: " + e.getMessage());
            return new HashMap<>();
        }
    }

    public static void saveUsers(Map<String, User> users) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(USERS_FILE))) {
            oos.writeObject(users);
        } catch (Exception e) {
            System.out.println("Failed to save users: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Product> loadProducts() {
        File f = new File(PRODUCTS_FILE);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Product>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Failed to load products: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void saveProducts(List<Product> products) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PRODUCTS_FILE))) {
            oos.writeObject(products);
        } catch (Exception e) {
            System.out.println("Failed to save products: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static List<Order> loadOrders() {
        File f = new File(ORDERS_FILE);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<Order>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Failed to load orders: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public static void saveOrders(List<Order> orders) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ORDERS_FILE))) {
            oos.writeObject(orders);
        } catch (Exception e) {
            System.out.println("Failed to save orders: " + e.getMessage());
        }
    }
}
