
package ejercicio6semana2;

import java.util.Scanner;
public class Ejercicio6Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de vendedores (N): ");
        int n = sc.nextInt();
        System.out.print("Ingrese el número de años (M): ");
        int m = sc.nextInt();

        double[][] ventas = new double[n][m];

        System.out.println("\n--- Registro de Ventas ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Ventas del Vendedor " + (i + 1) + " en el Año " + (j + 1) + ": ");
                ventas[i][j] = sc.nextDouble();
            }
        }

        double[] ventasPorVendedor = new double[n];
        double[] ventasPorAnio = new double[m];
        double totalEmpresa = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                ventasPorVendedor[i] += ventas[i][j];
                ventasPorAnio[j] += ventas[i][j];
                totalEmpresa += ventas[i][j];
            }
        }

        System.out.println("REPORTE CONSOLIDADO");

        System.out.println("\n--- Ventas por Vendedor ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Vendedor " + (i + 1) + ": $" + ventasPorVendedor[i]);
        }

        System.out.println("\n--- Ventas por Año ---");
        for (int j = 0; j < m; j++) {
            System.out.println("Año " + (j + 1) + ": $" + ventasPorAnio[j]);
        }

        System.out.println("\n--- Total Global ---");
        System.out.println("Ventas totales de la empresa: $" + totalEmpresa);

        sc.close();
    }
    
}
