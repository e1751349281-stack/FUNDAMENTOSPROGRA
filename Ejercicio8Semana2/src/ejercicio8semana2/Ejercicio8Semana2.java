
package ejercicio8semana2;

import java.util.Scanner;
public class Ejercicio8Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de operarios (N): ");
        int n = sc.nextInt();

        String[] codigos = new String[n];
        double[] horasAusencia = new double[n];
        int[] defectuosos = new int[n];
        int[] producidos = new int[n];
        int[] grados = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Datos del Operario " + (i + 1) + " ---");
            System.out.print("Código: ");
            codigos[i] = sc.next();
            System.out.print("Horas de ausencia: ");
            horasAusencia[i] = sc.nextDouble();
            System.out.print("Pupitres defectuosos: ");
            defectuosos[i] = sc.nextInt();
            System.out.print("Pupitres producidos: ");
            producidos[i] = sc.nextInt();

            boolean c1 = horasAusencia[i] <= 3;
            boolean c2 = defectuosos[i] < 300;
            boolean c3 = producidos[i] > 10000;

            if (c1 && c2 && c3) {
                grados[i] = 20;
            } else if (c2 && c3) {
                grados[i] = 15;
            } else if (c1 && c3) {
                grados[i] = 13;
            } else if (c1 && c2) {
                grados[i] = 12;
            } else if (c3) {
                grados[i] = 9;
            } else if (c2) {
                grados[i] = 8;
            } else if (c1) {
                grados[i] = 7;
            } else {
                grados[i] = 5;
            }
        }

        System.out.printf("%-10s %-10s %-12s %-12s %-10s\n", "CÓDIGO", "AUSENCIA", "DEFECTUOSOS", "PRODUCIDOS", "GRADO");

        for (int i = 0; i < n; i++) {
            System.out.printf("%-10s %-10.1f %-12d %-12d %-10d\n", 
                codigos[i], horasAusencia[i], defectuosos[i], producidos[i], grados[i]);
        }
        
        sc.close();
    }
    
}
