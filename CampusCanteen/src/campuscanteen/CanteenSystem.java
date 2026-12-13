package campuscanteen;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class CanteenSystem {
    private final List<MenuItem> menu = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();
    private int nextToken = 101;

    public CanteenSystem() {
        menu.add(new MenuItem(1, "Burger", 60));
        menu.add(new MenuItem(2, "Pizza", 120));
        menu.add(new MenuItem(3, "Sandwich", 50));
        menu.add(new MenuItem(4, "Cold Coffee", 70));
        menu.add(new MenuItem(5, "Momos", 80));
        menu.add(new MenuItem(6, "Masala Dosa", 90));
    }

    public void displayMenu() {
        System.out.println("\n------------- DAILY MENU -------------");
        for (MenuItem item : menu) System.out.println(item);
        System.out.println("--------------------------------------");
    }

    public MenuItem findMenuItem(int id) {
        for (MenuItem item : menu) {
            if (item.getId() == id) return item;
        }
        return null;
    }

    public Order placeOrder(String studentName, List<OrderItem> cart) {
        if (cart == null || cart.isEmpty()) return null;
        Order order = new Order(nextToken++, studentName, cart);
        orders.add(order);
        return order;
    }

    public boolean cancelOrder(int token) {
        Order order = findOrder(token);
        if (order == null || order.getStatus() != OrderStatus.PLACED) return false;
        order.setStatus(OrderStatus.CANCELLED);
        return true;
    }

    public Order findOrder(int token) {
        for (Order order : orders) {
            if (order.getToken() == token) return order;
        }
        return null;
    }

    public int getQueuePosition(int token) {
        Order target = findOrder(token);
        if (target == null || !target.isInQueue()) return 0;

        int position = 0;
        for (Order order : orders) {
            if (order.isInQueue() && order.getToken() <= token) position++;
        }
        return position;
    }

    public boolean advanceOrderStatus(int token) {
        Order order = findOrder(token);
        if (order == null) return false;

        switch (order.getStatus()) {
            case PLACED -> order.setStatus(OrderStatus.PREPARING);
            case PREPARING -> order.setStatus(OrderStatus.READY);
            case READY -> order.setStatus(OrderStatus.PICKED_UP);
            default -> { return false; }
        }
        return true;
    }

    public void displayAllOrders() {
        System.out.println("\n------------- ALL ORDERS -------------");
        if (orders.isEmpty()) {
            System.out.println("No orders have been placed yet.");
            return;
        }
        for (Order order : orders) {
            System.out.printf("Token: %d | Student: %s | Total: Rs. %.2f | Status: %s%n",
                    order.getToken(), order.getStudentName(), order.getTotal(), order.getStatus());
        }
    }

    public void displaySalesAnalytics() {
        LocalDate today = LocalDate.now();
        int orderCount = 0;
        double revenue = 0;

        for (Order order : orders) {
            if (order.getCreatedAt().toLocalDate().equals(today)
                    && order.getStatus() != OrderStatus.CANCELLED) {
                orderCount++;
                revenue += order.getTotal();
            }
        }

        System.out.println("\n--------- TODAY'S SALES ---------");
        System.out.println("Date             : " + today);
        System.out.println("Non-cancelled orders: " + orderCount);
        System.out.printf("Total sales      : Rs. %.2f%n", revenue);
        System.out.println("---------------------------------");
    }

    public void toggleItemAvailability(int id) {
        MenuItem item = findMenuItem(id);
        if (item == null) {
            System.out.println("Menu item not found.");
            return;
        }
        item.setAvailable(!item.isAvailable());
        System.out.println(item.getName() + " is now "
                + (item.isAvailable() ? "AVAILABLE." : "UNAVAILABLE."));
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }
}
