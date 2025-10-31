package Ecommerce2;

public class ReceiptGenerator {
    public void generateReceipt(Order order) {
        System.out.println("\n======= RECEIPT =======");
        System.out.println("Order ID: " + order.getId());
        System.out.println("Customer: " + order.getUsername());
        System.out.println("Product: " + order.getProduct().getName());
        System.out.println("Price: ₹" + order.getProduct().getPrice());
        System.out.println("Status: " + order.getStatus());
        System.out.println("=======================\n");
    }
}
