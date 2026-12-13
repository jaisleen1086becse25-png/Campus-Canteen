package campuscanteen;

import java.time.LocalDateTime;
import java.util.List;

public class Order {
    private final int token;
    private final String studentName;
    private final List<OrderItem> items;
    private final LocalDateTime createdAt;
    private OrderStatus status;

    public Order(int token, String studentName, List<OrderItem> items) {
        this.token = token;
        this.studentName = studentName;
        this.items = List.copyOf(items);
        this.createdAt = LocalDateTime.now();
        this.status = OrderStatus.PLACED;
    }

    public int getToken() { return token; }
    public String getStudentName() { return studentName; }
    public List<OrderItem> getItems() { return items; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) total += item.getSubtotal();
        return total;
    }

    public boolean isInQueue() {
        return status == OrderStatus.PLACED || status == OrderStatus.PREPARING;
    }

    public void printReceipt() {
        System.out.println("\n--------- ORDER RECEIPT ---------");
        System.out.println("Pickup token : " + token);
        System.out.println("Student     : " + studentName);
        for (OrderItem item : items) System.out.println(item);
        System.out.printf("Total       : Rs. %.2f%n", getTotal());
        System.out.println("Status      : " + status);
        System.out.println("---------------------------------");
    }
}
