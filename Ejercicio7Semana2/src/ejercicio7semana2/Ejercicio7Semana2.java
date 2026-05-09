
package ejercicio7semana2;

import java.util.Scanner;
public class Ejercicio7Semana2 {


    public static void main(String[] args) {
                Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de estudiantes (N): ");
        int n = sc.nextInt();
        int materias = 8;

        double[][] notas = new double[n][materias];
        String[] codigos = new String[n];

        for (int i = 0; i < n; i++) {
            System.out.print("\nIngrese el código del estudiante " + (i + 1) + ": ");
            codigos[i] = sc.next();
            for (int j = 0; j < materias; j++) {
                System.out.print("Calificación Materia " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
            }
        }

        double[] promedioEstudiante = new double[n];
        double mayorPromedio = -1;
        String estudianteTop = "";

        for (int i = 0; i < n; i++) {
            double suma = 0;
            for (int j = 0; j < materias; j++) {
                suma += notas[i][j];
            }
            promedioEstudiante[i] = suma / materias;
            
            if (promedioEstudiante[i] > mayorPromedio) {
                mayorPromedio = promedioEstudiante[i];
                estudianteTop = codigos[i];
            }
        }

        double[] promedioMateria = new double[materias];
        int[] aprobados = new int[materias];
        int[] reprobados = new int[materias];

        for (int j = 0; j < materias; j++) {
            double sumaMateria = 0;
            for (int i = 0; i < n; i++) {
                sumaMateria += notas[i][j];
                
                if (notas[i][j] >= 7 && notas[i][j] <= 10) {
                    aprobados[j]++;
                } else if (notas[i][j] < 7) {
                    reprobados[j]++;
                }
            }
            promedioMateria[j] = sumaMateria / n;
        }

        System.out.println("REPORTE ACADÉMICO");

        System.out.println("\n--- Promedio por Estudiante ---");
        for (int i = 0; i < n; i++) {
            System.out.println("Código: " + codigos[i] + " | Promedio: " + String.format("%.2f", promedioEstudiante[i]));
        }

        System.out.println("\n--- Estadísticas por Materia ---");
        for (int j = 0; j < materias; j++) {
            System.out.println("Materia " + (j + 1) + ":");
            System.out.println("  > Promedio: " + String.format("%.2f", promedioMateria[j]));
            System.out.println("  > Aprobados: " + aprobados[j]);
            System.out.println("  > Reprobados: " + reprobados[j]);
        }

        System.out.println("\n--- Excelencia Académica ---");
        System.out.println("El estudiante con mayor promedio es " + estudianteTop + " con " + String.format("%.2f", mayorPromedio));

        sc.close(); 
    }
    
}
