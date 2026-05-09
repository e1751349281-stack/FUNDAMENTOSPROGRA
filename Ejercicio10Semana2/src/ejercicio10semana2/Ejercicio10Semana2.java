
package ejercicio10semana2;

import java.util.Scanner;
public class Ejercicio10Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        
        // a. Registrar pedidos en una lista (usando arreglos simples)
        System.out.print("Numero de pedidos a registrar: "); 
        int n = sc.nextInt();

        String[] clientes = new String[n];
        String[] platos = new String[n];
        int[] cantidades = new int[n];
        double[] preciosUnitarios = new double[n];
        double[] totalesPorPedido = new double[n];

        for(int i = 0; i < n; i++) {
            System.out.println("\nRegistro del Pedido #" + (i + 1));
            System.out.print("Nombre del cliente: "); clientes[i] = sc.next();
            System.out.print("Plato solicitado: "); platos[i] = sc.next();
            System.out.print("Cantidad: "); cantidades[i] = sc.nextInt();
            System.out.print("Precio Unitario: "); preciosUnitarios[i] = sc.nextDouble();

            // b. Calcular el total a pagar por cada pedido
            double subtotal = cantidades[i] * preciosUnitarios[i];

            // c. Aplicar un descuento del 10% si el pedido supera los 50 USD
            if(subtotal > 50) {
                subtotal = subtotal * 0.90; // Aplicación del descuento
            }
            totalesPorPedido[i] = subtotal;
        }

        // Variables para d y e
        double ingresoTotalRestaurante = 0;
        double maxVal = -1;
        int indiceMayorPedido = 0;

        System.out.println("\n--- RESUMEN DE PEDIDOS ---");
        for(int i = 0; i < n; i++) {
            System.out.println("Cliente: " + clientes[i] + " | Plato: " + platos[i] + " | Total: $" + totalesPorPedido[i]);
            
            // d. Calcular el ingreso total del restaurante
            ingresoTotalRestaurante += totalesPorPedido[i]; // Acumulación de ingresos

            // e. Mostrar el pedido de mayor valor
            if(totalesPorPedido[i] > maxVal) {
                maxVal = totalesPorPedido[i]; // Identificación del valor máximo
                indiceMayorPedido = i;
            }
        }

        System.out.println("\n-------------------------------------------");
        System.out.println("Ingreso total del restaurante: $" + ingresoTotalRestaurante);
        System.out.println("Pedido de mayor valor: " + clientes[indiceMayorPedido] + 
                           " con un total de $" + maxVal + " (Plato: " + platos[indiceMayorPedido] + ")");
    }
    
}
