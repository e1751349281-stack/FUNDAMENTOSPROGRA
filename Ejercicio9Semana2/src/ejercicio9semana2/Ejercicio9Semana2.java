
package ejercicio9semana2;

import java.util.Scanner;
public class Ejercicio9Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        
        // a. Registrar varios medicamentos en una lista
        System.out.print("¿Cuántos tipos de medicamentos desea registrar?: "); 
        int n = sc.nextInt();
        
        String[] nombres = new String[n];
        int[] stock = new int[n];
        int[] min = new int[n];
        double[] precio = new double[n];
        
        for(int i = 0; i < n; i++) {
            System.out.println("\nRegistro del Medicamento #" + (i + 1));
            System.out.print("Nombre: "); nombres[i] = sc.next();
            System.out.print("Stock actual: "); stock[i] = sc.nextInt();
            System.out.print("Stock mínimo: "); min[i] = sc.nextInt();
            System.out.print("Precio unitario: "); precio[i] = sc.nextDouble();
        }
        
        // d. Actualizar el stock después de una venta
        System.out.print("\n¿Desea registrar una venta? (si/no): ");
        String respuesta = sc.next();
        
        if (respuesta.equalsIgnoreCase("si")) {
            System.out.print("Ingrese el nombre del medicamento vendido: ");
            String buscar = sc.next();
            boolean encontrado = false;
            
            for (int i = 0; i < n; i++) {
                if (nombres[i].equalsIgnoreCase(buscar)) {
                    encontrado = true;
                    System.out.print("Cantidad vendida: ");
                    int cantidad = sc.nextInt();
                    
                    if (cantidad <= stock[i]) {
                        stock[i] -= cantidad; // Actualización del inventario
                        System.out.println("Venta realizada. Nuevo stock de " + nombres[i] + ": " + stock[i]);
                    } else {
                        System.out.println("Error: No hay suficiente stock para esa venta.");
                    }
                    break;
                }
            }
            if (!encontrado) System.out.println("Medicamento no encontrado.");
        }

        // e. Mostrar un reporte general del inventario
        System.out.println("       REPORTE GENERAL DE INVENTARIO       ");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Nombre", "Stock", "Mínimo", "Precio");
        
        double valorTotalEconomico = 0;
        String alertas = "";

        for(int i = 0; i < n; i++) {
            // Visualización de datos
            System.out.printf("%-15s %-10d %-10d %-10.2f\n", nombres[i], stock[i], min[i], precio[i]);
            
            // c. Calcular el valor económico total del inventario
            valorTotalEconomico += (stock[i] * precio[i]);
            
            // b. Identificar medicamentos por debajo del mínimo para el reporte
            if(stock[i] < min[i]) {
                alertas += "- " + nombres[i] + " (Actual: " + stock[i] + " / Mín: " + min[i] + ")\n";
            }
        }

        System.out.println("-------------------------------------------");
        System.out.println("Valor total económico del inventario: $" + valorTotalEconomico);
        
        // b. Mostrar los medicamentos cuyo stock esté por debajo del mínimo
        if (!alertas.equals("")) {
            System.out.println("\nALERTA: MEDICAMENTOS POR DEBAJO DEL MÍNIMO:");
            System.out.print(alertas);
        } else {
            System.out.println("\nEstado del stock: Óptimo (Todos superan el mínimo).");
        }
    }
    
}
