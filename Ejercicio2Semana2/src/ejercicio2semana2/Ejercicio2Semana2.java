

package ejercicio2semana2;

import java.util.Scanner;
import java.util.Random;
public class Ejercicio2Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        
        int[] vectorOriginal = new int[20];
        
        for (int i = 0; i < vectorOriginal.length; i++) {
            vectorOriginal[i] = rnd.nextInt(50) + 1;
        }

        System.out.print("Vector Original: ");
        imprimirArreglo(vectorOriginal);

        System.out.print("\nIngrese un número para buscar su posición: ");
        int numeroBuscar = sc.nextInt();
        boolean encontrado = false;
        for (int i = 0; i < vectorOriginal.length; i++) {
            if (vectorOriginal[i] == numeroBuscar) {
                System.out.println("El número " + numeroBuscar + " se encuentra en la posición (índice): " + i);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("El número no se encuentra en el vector.");
        }

        int[] vectorImpares = new int[10];
        int j = 0;
        for (int i = 0; i < vectorOriginal.length; i++) {
            if (i % 2 != 0) {
                vectorImpares[j] = vectorOriginal[i];
                j++;
            }
        }
        System.out.print("\nVector de posiciones impares: ");
        imprimirArreglo(vectorImpares);

        int contadorMayores20 = 0;
        for (int elemento : vectorImpares) {
            if (elemento > 20) {
                contadorMayores20++;
            }
        }
        System.out.println("\nCantidad de elementos mayores a 20 en el segundo vector: " + contadorMayores20);
    }

    public static void imprimirArreglo(int[] arreglo) {
        System.out.print("[ ");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print(arreglo[i] + (i < arreglo.length - 1 ? ", " : ""));
        }
        System.out.println(" ]");
    }
    
}
