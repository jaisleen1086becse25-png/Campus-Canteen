package campuscanteen;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final CanteenSystem SYSTEM = new CanteenSystem();

    // Demo admin PIN. Change this before presenting your project.
    private static final String ADMIN_PIN = "1234";

    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("       CAMPUS CANTEEN SYSTEM");
        System.out.println("   Pre-Order and Queue Management");
        System.out.println("======================================");

        boolean running = true;
        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Student");
            System.out.println("2. Admin");
            System.out.println("3. Exit");

            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1 -> studentMenu();
                case 2 -> adminLogin();
                case 3 -> {
                    running = false;
                    System.out.println("Thank you for using Campus Canteen!");
                }
                default -> System.out.println("Please select 1, 2, or 3.");
            }
        }
        SCANNER.close();
    }


    private static void studentMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nSTUDENT MENU");
            System.out.println("1. Browse daily menu");
            System.out.println("2. Place an order");
            System.out.println("3. Cancel an order");
            System.out.println("4. Track an order");
            System.out.println("5. Back");

            switch (readInt("Enter choice: ")) {
                case 1 -> SYSTEM.displayMenu();
                case 2 -> placeOrder();
                case 3 -> cancelOrder();
                case 4 -> trackOrder();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void placeOrder() {
        String name = readNonEmpty("Enter student name: ");
        List<OrderItem> cart = new ArrayList<>();
        SYSTEM.displayMenu();

        while (true) {
            int id = readInt("Enter item ID (0 to finish): ");
            if (id == 0) break;

            MenuItem item = SYSTEM.findMenuItem(id);
            if (item == null) {
                System.out.println("Invalid item ID.");
                continue;
            }
            if (!item.isAvailable()) {
                System.out.println("Sorry, this item is currently unavailable.");
                continue;
            }

            int quantity = readInt("Enter quantity: ");
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }
            cart.add(new OrderItem(item, quantity));
            System.out.println("Added to cart.");
        }

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty. No order was placed.");
            return;
        }

        Order order = SYSTEM.placeOrder(name, cart);
        order.printReceipt();
        System.out.println("Your current queue position is: "
                + SYSTEM.getQueuePosition(order.getToken()));
        System.out.println("Estimated wait: approximately "
                + ((SYSTEM.getQueuePosition(order.getToken()) - 1) * 5)
                + " minute(s).");
    }

    private static void cancelOrder() {
        int token = readInt("Enter pickup token: ");
        if (SYSTEM.cancelOrder(token)) {
            System.out.println("Order cancelled successfully.");
        } else {
            System.out.println("Order not found or it can no longer be cancelled.");
        }
    }

    private static void trackOrder() {
        int token = readInt("Enter pickup token: ");
        Order order = SYSTEM.findOrder(token);
        if (order == null) {
            System.out.println("No order found with that token.");
            return;
        }
        order.printReceipt();
        if (order.isInQueue()) {
            int position = SYSTEM.getQueuePosition(token);
            System.out.println("Queue position: " + position);
            System.out.println("Estimated wait: approximately "
                    + ((position - 1) * 5) + " minute(s).");
        }
    }

    private static void adminLogin() {
        String pin = readNonEmpty("Enter admin PIN: ");
        if (!ADMIN_PIN.equals(pin)) {
            System.out.println("Incorrect PIN.");
            return;
        }
        adminMenu();
    }

    private static void adminMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\nADMIN MENU");
            System.out.println("1. View all orders");
            System.out.println("2. Update kitchen status");
            System.out.println("3. View today's sales analytics");
            System.out.println("4. Mark menu item available/unavailable");
            System.out.println("5. Back");

            switch (readInt("Enter choice: ")) {
                case 1 -> SYSTEM.displayAllOrders();
                case 2 -> updateKitchenStatus();
                case 3 -> SYSTEM.displaySalesAnalytics();
                case 4 -> toggleAvailability();
                case 5 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void updateKitchenStatus() {
        int token = readInt("Enter pickup token: ");
        Order order = SYSTEM.findOrder(token);
        if (order == null) {
            System.out.println("Order not found.");
            return;
        }
        if (SYSTEM.advanceOrderStatus(token)) {
            System.out.println("Order status updated to: " + order.getStatus());
        } else {
            System.out.println("This order cannot be updated from status: " + order.getStatus());
        }
    }

    private static void toggleAvailability() {
        SYSTEM.displayMenu();
        int id = readInt("Enter item ID to toggle availability: ");
        SYSTEM.toggleItemAvailability(id);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = SCANNER.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }
}