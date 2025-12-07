package modules;

public class Product {

    private int quantity;
    private double price;

    public Product(int quantity, double price) {
        this.quantity = quantity;
        this.price = price;
    }

    // --- GETTERS ---
    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    // --- SETTERS ---
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
