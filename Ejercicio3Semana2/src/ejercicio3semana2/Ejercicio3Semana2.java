
package ejercicio3semana2;

import java.util.Scanner;
public class Ejercicio3Semana2 {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de empleados a registrar (N): ");
        int n = sc.nextInt();
        sc.nextLine();

        String[] codigos = new String[n];
        String[] nombres = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEmpleado " + (i + 1) + ":");
            System.out.print("Código: ");
            codigos[i] = sc.nextLine();
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();
        }

        System.out.print("\nIngrese el código del empleado que desea buscar: ");
        String codigoBusqueda = sc.nextLine();
        
        boolean encontrado = false;
        for (int i = 0; i < n; i++) {
            if (codigos[i].equalsIgnoreCase(codigoBusqueda)) {
                System.out.println("El empleado con código " + codigoBusqueda + " es: " + nombres[i]);
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Error: No se encontró ningún empleado con el código ingresado.");
        }
        
        sc.close();
    }
    
}
