package Ecommerce2;

import java.util.*;

public class OrderManager {
    List<Order> orders;
    private int nextOrderId = 1;

    public OrderManager() {
        this.orders = Storage.loadOrders();
        for (Order o : orders) nextOrderId = Math.max(nextOrderId, o.getId() + 1);
    }

    public void placeOrder(String username, Product product) {
        Order o = new Order(nextOrderId++, username, product);
        orders.add(o);
        Storage.saveOrders(orders);
        System.out.println("Order placed: " + o);
    }

    public void viewOrdersForUser(String username) {
        boolean found = false;
        for (Order o : orders) {
            if (o.getUsername().equals(username)) {
                System.out.println(o);
                found = true;
            }
        }
        if (!found) System.out.println("No orders for user: " + username);
    }

    public void viewAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders in system.");
            return;
        }
        for (Order o : orders) System.out.println(o);
    }

    public Order getOrderById(int id) {
        for (Order o : orders) if (o.getId() == id) return o;
        return null;
    }

    public void updateOrderStatus(int orderId, OrderStatus newStatus) {
        Order o = getOrderById(orderId);
        if (o == null) {
            System.out.println("Order not found.");
            return;
        }
        o.setStatus(newStatus);
        Storage.saveOrders(orders);
        System.out.println("Order updated: " + o);
    }
}
