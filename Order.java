package Ecommerce2;

import java.io.Serializable;

public class Order implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String username;
    private Product product;
    private OrderStatus status;

    public Order(int id, String username, Product product) {
        this.id = id;
        this.username = username;
        this.product = product;
        this.status = OrderStatus.Ordered;
    }

    public int getId() { return id; }
    public String getUsername() { return username; }
    public Product getProduct() { return product; }
    public OrderStatus getStatus() { return status; }

    public void setStatus(OrderStatus status) { this.status = status; }

    @Override
    public String toString() {
        return id + ". " + product.getName() + " - " + status + " (User: " + username + ")";
    }
}
