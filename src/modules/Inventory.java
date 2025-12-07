package modules;

import main.Main;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Inventory {

    // Mapa: nombre del producto -> Product (cantidad + precio)
    private Map<String, Product> products;

    public Inventory() {
        products = new HashMap<>();
    }

    public void manageInventory() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n==================================================");
            System.out.println("\n--- GESTION DE INVENTARIO ---");
            System.out.println("\t1. Agregar Producto");
            System.out.println("\t2. Ver Inventario");
            System.out.println("\t3. Regresar");
            System.out.print("\tSeleccione una opción: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    Main.clearConsole();
                    System.out.print("Ingrese el nombre del producto: ");
                    String productName = scanner.nextLine().trim().toLowerCase();

                    System.out.print("Ingrese la cantidad: ");
                    int quantity = Integer.parseInt(scanner.nextLine());

                    System.out.print("Ingrese precio unitario. S/: ");
                    double price = Double.parseDouble(scanner.nextLine());

                    // Verificar si ya existe el producto
                    Product existing = products.get(productName);
                    if (existing != null) {
                        // Sumar cantidad al ya existente
                        existing.setQuantity(existing.getQuantity() + quantity);
                        // Si quisieras actualizar el precio también:
                        // existing.setPrice(price);
                    } else {
                        // Nuevo producto
                        products.put(productName, new Product(quantity, price));
                    }

                    Main.clearConsole();
                    System.out.println("Producto agregado correctamente.");
                    break;

                case "2":
                    Main.clearConsole();
                    printInventory();
                    break;

                case "3":
                    return;

                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }

    // ===== Métodos usados por Sales y Reports =====

    public int getStock(String productName) {
        if (productName == null) return 0;
        productName = productName.trim().toLowerCase();
        Product p = products.get(productName);
        return (p == null) ? 0 : p.getQuantity();
    }

    public void updateStock(String productName, int newStock) {
        if (productName == null) return;
        productName = productName.trim().toLowerCase();
        Product p = products.get(productName);
        if (p != null) {
            p.setQuantity(newStock);
        }
    }

    public void printInventory() {
        System.out.println("--- INVENTARIO ---");
        System.out.println("\tPRODUCTO\t\tCANTIDAD\tPRECIO");
        int index = 1;
        for (Map.Entry<String, Product> entry : products.entrySet()) {
            Product p = entry.getValue();
            System.out.printf("\t%d. %-15s\t%d\t\tS/ %.2f%n",
                    index, entry.getKey(), p.getQuantity(), p.getPrice());
            index++;
        }
        System.out.println("\n*Son todos los productos en el inventario.*");
    }

    public Map<String, Product> getProducts() {
        return products;
    }

    public Product getProduct(String name) {
        if (name == null) return null;
        name = name.trim().toLowerCase();
        return products.get(name);
    }
}
