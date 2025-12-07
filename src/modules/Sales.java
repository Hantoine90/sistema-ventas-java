package modules;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Sales {
    private Inventory inventory;
    private List<SaleRecord> salesHistory;  // Historial de ventas

    public Sales(Inventory inventory) {
        this.inventory = inventory;
        this.salesHistory = new ArrayList<>();
    }

    public void registerSale() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Registro de Venta ---");
        System.out.print("Ingrese el nombre del producto: ");
        String productName = scanner.nextLine().trim().toLowerCase();

        int currentStock = inventory.getStock(productName);

        if (currentStock == 0) {
            System.out.println("El producto no existe en el inventario o su stock es 0.");
            return;
        }

        // Obtener precio del producto
        Product p = inventory.getProduct(productName);
        double price = p.getPrice();

        System.out.println("Stock actual: " + currentStock);
        System.out.println("Precio unitario: S/ " + price);

        System.out.print("Ingrese la cantidad vendida: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        if (currentStock < quantity) {
            System.out.println("Error: Stock insuficiente.");
            return;
        }

        // Calcular total
        double totalSale = quantity * price;
        System.out.println("Total de la venta: S/ " + totalSale);

        // Actualizar stock
        inventory.updateStock(productName, currentStock - quantity);

        // Guardar venta en el historial
        salesHistory.add(new SaleRecord(productName, quantity, price, totalSale));

        System.out.println("Venta registrada correctamente.");
    }

    // 👇 getter para que Reports pueda ver las ventas
    public List<SaleRecord> getSalesHistory() {
        return salesHistory;
    }
}
