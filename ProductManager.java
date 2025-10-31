package Ecommerce2;

import java.util.*;

public class ProductManager {
    private List<Product> products;
    private int nextId = 1;

    public ProductManager() {
        this.products = Storage.loadProducts();
        // determine nextId
        for (Product p : products) {
            nextId = Math.max(nextId, p.getId() + 1);
        }
    }

    public void addProduct(String name, double price, int stock) {
        Product p = new Product(nextId++, name, price, stock);
        products.add(p);
        Storage.saveProducts(products);
        System.out.println("Product added: " + p);
    }

    public void updateProduct(int id, String name, double price, int stock) {
        Product p = getById(id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        p.setName(name);
        p.setPrice(price);
        p.setStock(stock);
        Storage.saveProducts(products);
        System.out.println("Product updated: " + p);
    }

    public void deleteProduct(int id) {
        Product p = getById(id);
        if (p == null) {
            System.out.println("Product not found.");
            return;
        }
        products.remove(p);
        Storage.saveProducts(products);
        System.out.println("Product deleted: " + id);
    }

    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }
        for (Product p : products) {
            System.out.println(p);
        }
    }

    public Product getById(int id) {
        for (Product p : products) if (p.getId() == id) return p;
        return null;
    }

    public boolean reduceStock(int id) {
        Product p = getById(id);
        if (p == null) return false;
        if (p.getStock() <= 0) return false;
        p.setStock(p.getStock() - 1);
        Storage.saveProducts(products);
        return true;
    }
}
