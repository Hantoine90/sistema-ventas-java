package main;
import modules.Inventory;
import modules.Sales;
import modules.Reports;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Inventory inventory = new Inventory();
        Sales sales = new Sales(inventory);
        Reports reports = new Reports(inventory, sales);
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n==================================================");
            System.out.println("\n=== Sistema de Gestión Simplificada de MYPEs ===");   
            System.out.println("\t1. Gestionar Inventario");
            System.out.println("\t2. Registrar Venta");
            System.out.println("\t3. Generar Reporte");
            System.out.println("\t4. Salir");
            System.out.print("\tSeleccione una opción: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    clearConsole(); 
                    inventory.manageInventory();
                    break;
                case "2":
                    clearConsole(); 
                    sales.registerSale();
                    break;
                case "3":
                    clearConsole(); 
                    reports.generateReport();
                    break;
                case "4":
                    clearConsole(); 
                    System.out.println("Saliendo del sistema...");
                    return;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        }
    }



public static void clearConsole() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls")
                    .inheritIO()
                    .start()
                    .waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            System.out.println("No se pudo limpiar la consola.");
        }
    }
}