package modules;

public class SaleRecord {
    private String productName;
    private int quantity;
    private double unitPrice;
    private double total;

    public SaleRecord(String productName, int quantity, double unitPrice, double total) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = total;
    }

    public String getProductName() {
        return productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotal() {
        return total;
    }
}
