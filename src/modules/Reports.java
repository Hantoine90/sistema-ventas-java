package modules;

import java.util.List;

public class Reports {
    private Inventory inventory;
    private Sales sales;

    public Reports(Inventory inventory, Sales sales) {
        this.inventory = inventory;
        this.sales = sales;
    }

    public void generateReport() {
        System.out.println("\n--- GENERACION DE REPORTES ---");

        // 1) Mostrar inventario actual (opcional pero útil)
        System.out.println("\nInventario Actual:");
        inventory.printInventory();

        // 2) Mostrar ventas realizadas
        System.out.println("\nVentas realizadas:");

        List<SaleRecord> history = sales.getSalesHistory();

        if (history.isEmpty()) {
            System.out.println("\tNo hay ventas registradas todavía.");
            return;
        }

        System.out.println("\tN°\tPRODUCTO\tCANTIDAD\tP.UNIT\t\tTOTAL");
        int index = 1;
        double grandTotal = 0.0;

        for (SaleRecord record : history) {
            System.out.printf(
                "\t%d.\t%-10s\t%d\t\tS/ %.2f\tS/ %.2f%n",
                index,
                record.getProductName(),
                record.getQuantity(),
                record.getUnitPrice(),
                record.getTotal()
            );
            grandTotal += record.getTotal();
            index++;
        }

        System.out.println("\n\tTOTAL GENERAL DE VENTAS: S/ " + String.format("%.2f", grandTotal));
    }
}
