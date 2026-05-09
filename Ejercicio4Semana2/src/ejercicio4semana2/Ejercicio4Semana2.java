
package ejercicio4semana2;

import java.util.Scanner;
import java.util.Random;
public class Ejercicio4Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- OPERACIONES CON MATRICES ---");
            System.out.println("1. Sumar Matrices");
            System.out.println("2. Restar Matrices");
            System.out.println("3. Multiplicar Matrices");
            System.out.println("4. Trasponer Matriz");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1: case 2:
                    operarSumaResta(opcion == 1);
                    break;
                case 3:
                    operarMultiplicacion();
                    break;
                case 4:
                    operarTraspuesta();
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 5);
    }

    public static int[][] generarMatriz(int f, int c) {
        Random rnd = new Random();
        int[][] matriz = new int[f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                matriz[i][j] = rnd.nextInt(10);
            }
        }
        return matriz;
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int elemento : fila) {
                System.out.print(elemento + "\t");
            }
            System.out.println();
        }
    }

    public static void operarSumaResta(boolean esSuma) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese filas: "); int f = sc.nextInt();
        System.out.print("Ingrese columnas: "); int c = sc.nextInt();

        int[][] m1 = generarMatriz(f, c);
        int[][] m2 = generarMatriz(f, c);
        int[][] resultado = new int[f][c];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                resultado[i][j] = esSuma ? m1[i][j] + m2[i][j] : m1[i][j] - m2[i][j];
            }
        }
        System.out.println("\nMatriz A:"); imprimirMatriz(m1);
        System.out.println("\nMatriz B:"); imprimirMatriz(m2);
        System.out.println("\nResultado:"); imprimirMatriz(resultado);
    }

    public static void operarMultiplicacion() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Filas M1: "); int f1 = sc.nextInt();
        System.out.print("Columnas M1 / Filas M2: "); int c1f2 = sc.nextInt();
        System.out.print("Columnas M2: "); int c2 = sc.nextInt();

        int[][] m1 = generarMatriz(f1, c1f2);
        int[][] m2 = generarMatriz(c1f2, c2);
        int[][] res = new int[f1][c2];

        for (int i = 0; i < f1; i++) {
            for (int j = 0; j < c2; j++) {
                for (int k = 0; k < c1f2; k++) {
                    res[i][j] += m1[i][k] * m2[k][j];
                }
            }
        }
        System.out.println("\nResultado de multiplicación:");
        imprimirMatriz(res);
    }

    public static void operarTraspuesta() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Filas: "); int f = sc.nextInt();
        System.out.print("Columnas: "); int c = sc.nextInt();

        int[][] m = generarMatriz(f, c);
        int[][] t = new int[c][f];

        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                t[j][i] = m[i][j];
            }
        }
        System.out.println("\nMatriz Original:"); imprimirMatriz(m);
        System.out.println("\nMatriz Traspuesta:"); imprimirMatriz(t);
    }

   
    
}
