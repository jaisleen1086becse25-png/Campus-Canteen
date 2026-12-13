package campuscanteen;

public class OrderItem {
    private final MenuItem menuItem;
    private final int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }
    public double getSubtotal() { return menuItem.getPrice() * quantity; }

    @Override
    public String toString() {
        return menuItem.getName() + " x " + quantity + " = Rs. "
                + String.format("%.2f", getSubtotal());
    }
}
