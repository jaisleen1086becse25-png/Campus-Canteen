package campuscanteen;

public class MenuItem {
    private final int id;
    private final String name;
    private final double price;
    private boolean available;

    public MenuItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.available = true;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return id + ". " + name + " - Rs. " + String.format("%.2f", price)
                + (available ? "" : " (UNAVAILABLE)");
    }
}
