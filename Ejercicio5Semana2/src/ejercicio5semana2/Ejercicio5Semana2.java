
package ejercicio5semana2;

import java.util.Scanner;
public class Ejercicio5Semana2 {

    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de artículos (N): ");
        int n = sc.nextInt();
        System.out.print("Ingrese la cantidad de sucursales (M): ");
        int m = sc.nextInt();

        double[][] precios = new double[n][m];
        int[][] cantidades = new int[n][m];

        System.out.println("\n--- Registro de Precios por Sucursal ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Precio Art " + (i + 1) + " en Suc " + (j + 1) + ": ");
                precios[i][j] = sc.nextDouble();
            }
        }

        System.out.println("\n--- Registro de Cantidades Vendidas ---");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print("Cant. vendida Art " + (i + 1) + " en Suc " + (j + 1) + ": ");
                cantidades[i][j] = sc.nextInt();
            }
        }

        double[] totalPorArticulo = new double[n];
        double[] totalPorSucursal = new double[m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                double ventaCelda = precios[i][j] * cantidades[i][j];
                totalPorArticulo[i] += ventaCelda;
                totalPorSucursal[j] += ventaCelda;
            }
        }

        System.out.println("REPORTE DE VENTAS TOTALES");

        System.out.println("\n--- Total por Artículo (Ingresos) ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Artículo " + (i + 1) + ": $" + totalPorArticulo[i]);
        }

        System.out.println("\n--- Total por Sucursal (Ingresos) ---");
        for (int j = 0; j < m; j++) {
            System.out.println("Sucursal " + (j + 1) + ": $" + totalPorSucursal[j]);
        }

        sc.close();
    }
    
}
