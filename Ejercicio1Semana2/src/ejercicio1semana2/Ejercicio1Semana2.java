
package ejercicio1semana2;

import java.util.Scanner;
import java.util.ArrayList;

public class Ejercicio1Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de estudiantes (N): ");
        int n = sc.nextInt();

        String[] matematica = new String[n];
        String[] ingles = new String[n];

        System.out.println("\n--- Registro de Matemática ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Cédula estudiante " + (i + 1) + ": ");
            matematica[i] = sc.next();
        }

        System.out.println("\n--- Registro de Inglés ---");
        for (int i = 0; i < n; i++) {
            System.out.print("Cédula estudiante " + (i + 1) + ": ");
            ingles[i] = sc.next();
        }

        ArrayList<String> ambosList = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (matematica[i].equals(ingles[j])) {
                    ambosList.add(matematica[i]);
                    break; 
                }
            }
        }

        String[] reprobaronAmbas = ambosList.toArray(new String[0]);

        System.out.println("RESULTADOS");

        System.out.print("Reprobados MATEMÁTICA: ");
        imprimirArreglo(matematica);

        System.out.print("Reprobados INGLÉS: ");
        imprimirArreglo(ingles);

        System.out.print("Reprobados AMBAS MATERIAS: ");
        if (reprobaronAmbas.length > 0) {
            imprimirArreglo(reprobaronAmbas);
        } else {
            System.out.println("No hay estudiantes en común.");
        }
    }

    public static void imprimirArreglo(String[] arreglo) {
        System.out.print("[ ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println(" ]");
    }
    
}
