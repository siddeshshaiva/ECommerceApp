package Ecommerce2;

import java.util.Scanner;

public class ECommerceApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        AuthSystem auth = new AuthSystem();
        ProductManager pm = new ProductManager();
        OrderManager om = new OrderManager();
        ReceiptGenerator rg = new ReceiptGenerator();

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("3) Exit");
            System.out.print("Choice: ");
            String ch = sc.nextLine().trim();

            if (ch.equals("1")) {
                System.out.print("Username: "); String u = sc.nextLine().trim();
                System.out.print("Password: "); String p = sc.nextLine().trim();
                System.out.print("Role (Admin/Customer): "); String r = sc.nextLine().trim();
                auth.register(u, p, r);

            } else if (ch.equals("2")) {
                System.out.print("Username: "); String u = sc.nextLine().trim();
                System.out.print("Password: "); String p = sc.nextLine().trim();
                User user = auth.login(u, p);
                if (user == null) continue;

                if (user.getRole().equalsIgnoreCase("Admin")) {
                    adminMenu(sc, pm, om, rg);
                } else {
                    customerMenu(sc, pm, om, user);
                }
            } else if (ch.equals("3")) {
                System.out.println("Goodbye!");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    private static void adminMenu(Scanner sc, ProductManager pm, OrderManager om, ReceiptGenerator rg) {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1) Create Product");
            System.out.println("2) Update Product");
            System.out.println("3) Delete Product");
            System.out.println("4) View Products");
            System.out.println("5) View Orders");
            System.out.println("6) Update Order Status");
            System.out.println("7) Generate Receipt");
            System.out.println("8) Logout");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();

            switch (c) {
                case "1":
                    System.out.print("Name: "); String name = sc.nextLine().trim();
                    System.out.print("Price: "); double price = readDouble(sc);
                    System.out.print("Stock: "); int stock = readInt(sc);
                    pm.addProduct(name, price, stock);
                    break;
                case "2":
                    System.out.print("Product ID: "); int uid = readInt(sc);
                    System.out.print("New name: "); String nname = sc.nextLine().trim();
                    System.out.print("New price: "); double nprice = readDouble(sc);
                    System.out.print("New stock: "); int nstock = readInt(sc);
                    pm.updateProduct(uid, nname, nprice, nstock);
                    break;
                case "3":
                    System.out.print("Product ID: "); int did = readInt(sc);
                    pm.deleteProduct(did);
                    break;
                case "4":
                    pm.viewProducts();
                    break;
                case "5":
                    om.viewAllOrders();
                    break;
                case "6":
                    om.viewAllOrders();
                    System.out.print("Order ID: "); int oid = readInt(sc);
                    System.out.println("Choose status: 1)Confirmed 2)Packed 3)Dispatched 4)Delivered 5)Cancelled");
                    String s = sc.nextLine().trim();
                    OrderStatus st = mapStatus(s);
                    if (st != null) om.updateOrderStatus(oid, st);
                    else System.out.println("Invalid status.");
                    break;
                case "7":
                    om.viewAllOrders();
                    System.out.print("Order ID for receipt: "); int rid = readInt(sc);
                    Order o = om.getOrderById(rid);
                    if (o != null) rg.generateReceipt(o);
                    else System.out.println("Order not found.");
                    break;
                case "8":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void customerMenu(Scanner sc, ProductManager pm, OrderManager om, User user) {
        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1) View Products");
            System.out.println("2) Order Product");
            System.out.println("3) View My Orders");
            System.out.println("4) Logout");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();

            switch (c) {
                case "1":
                    pm.viewProducts();
                    break;
                case "2":
                    pm.viewProducts();
                    System.out.print("Enter product ID to order: ");
                    int pid = readInt(sc);
                    Product p = pm.getById(pid);
                    if (p == null) {
                        System.out.println("Invalid product id.");
                    } else if (p.getStock() <= 0) {
                        System.out.println("Product out of stock.");
                    } else {
                        // reduce stock and place order
                        boolean reduced = pm.reduceStock(pid);
                        if (reduced) {
                            om.placeOrder(user.getUsername(), p);
                        } else {
                            System.out.println("Unable to place order (stock issue).");
                        }
                    }
                    break;
                case "3":
                    om.viewOrdersForUser(user.getUsername());
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static OrderStatus mapStatus(String s) {
        switch (s) {
            case "1": return OrderStatus.Confirmed;
            case "2": return OrderStatus.Packed;
            case "3": return OrderStatus.Dispatched;
            case "4": return OrderStatus.Delivered;
            case "5": return OrderStatus.Cancelled;
            default:
                try {
                    return OrderStatus.valueOf(s);
                } catch (Exception e) { return null; }
        }
    }

    private static int readInt(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try { return Integer.parseInt(line); }
            catch (NumberFormatException e) { System.out.print("Please enter a valid integer: "); }
        }
    }

    private static double readDouble(Scanner sc) {
        while (true) {
            String line = sc.nextLine().trim();
            try { return Double.parseDouble(line); }
            catch (NumberFormatException e) { System.out.print("Please enter a valid number: "); }
        }
    }
}
