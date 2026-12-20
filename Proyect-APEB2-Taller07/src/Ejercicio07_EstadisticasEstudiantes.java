import java.util.Arrays;
import java.util.Random;

/**
 * Ejercicio 07: "El primer ciclo paralelo C, cuenta con 24 estudiantes, de los cuales al finalizar el ciclo,
 * la Dirección de la carrera de Computación a solicitado las siguientes estadísticas en función a los promedios
 * obtenidos del ciclo por estudiantes (use 1 arreglo, no matrices, y para el promedio por estudiante, no ingrese
 * el valor, si se debe autogenerar).
 *
 * Promedio del ciclo, del paralelo C.
 * Listado de estudiantes con su nota por encima del promedio.
 * Listado de estudiantes con su nota por debajo del promedio.
 * Estudiante con la mejor calificación.
 * Estudiante con la calificación mas baja."
 *
 * @author Kenny Gualan, Tamara Fernandez.
 * @version 1.0
 */

public class Ejercicio07_EstadisticasEstudiantes {
    public static void main(String[] args) {
        Random rand = new Random ();
        double promedEstudiantes [] = new double [24];
        double promedCiclo = 0;
        int califMax = 0, califMin = 0;
        
        for (int i = 0; i < promedEstudiantes.length; i++) {
            promedEstudiantes[i] = rand.nextInt(1001) / 100.0; //Usar .0 para obtener resultado decimal
            promedCiclo += promedEstudiantes[i];
        }
        promedCiclo /= promedEstudiantes.length;
        
        System.out.printf("Promedios de estudiantes: %s\n\nPromedio del ciclo: %.2f\n", Arrays.toString(promedEstudiantes), promedCiclo);
        
        System.out.println("\nEstudiantes con nota por encima del promedio: ");
        for (int i = 0; i < promedEstudiantes.length; i++) {
            if (promedEstudiantes[i] > promedCiclo)
                System.out.println("Estudiante " + (i + 1) + ": " + promedEstudiantes[i]);
        }
        System.out.println("\nEstudiantes con nota por debajo del promedio: ");
        for (int i = 0; i < promedEstudiantes.length; i++) {
            if (promedEstudiantes[i] < promedCiclo)
                System.out.println("Estudiante " + (i + 1) + ": " + promedEstudiantes[i]);
        }
        
        for (int i = 0; i < promedEstudiantes.length; i++) {
            if (promedEstudiantes[i] > promedEstudiantes[califMax])
                califMax = i;
            if (promedEstudiantes[i] < promedEstudiantes[califMin])
                califMin = i;
        }
        System.out.printf("\nMejor calificacion: \nEstudiante %d: %.2f \nCalificacion mas baja: \nEstudiante %d: %.2f\n", califMax+1, promedEstudiantes[califMax], califMin+1, promedEstudiantes[califMin]);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Promedios de estudiantes: [0.17, 3.87, 5.1, 5.76, 1.86, 3.04, 3.42, 6.37, 9.69, 5.6, 3.48, 5.16, 9.76, 6.55, 9.33, 4.97, 4.35, 1.84, 9.87, 5.29, 8.56, 5.61, 1.23, 9.13]

Promedio del ciclo: 5,42

Estudiantes con nota por encima del promedio: 
Estudiante 4: 5.76
Estudiante 8: 6.37
Estudiante 9: 9.69
Estudiante 10: 5.6
Estudiante 13: 9.76
Estudiante 14: 6.55
Estudiante 15: 9.33
Estudiante 19: 9.87
Estudiante 21: 8.56
Estudiante 22: 5.61
Estudiante 24: 9.13

Estudiantes con nota por debajo del promedio: 
Estudiante 1: 0.17
Estudiante 2: 3.87
Estudiante 3: 5.1
Estudiante 5: 1.86
Estudiante 6: 3.04
Estudiante 7: 3.42
Estudiante 11: 3.48
Estudiante 12: 5.16
Estudiante 16: 4.97
Estudiante 17: 4.35
Estudiante 18: 1.84
Estudiante 20: 5.29
Estudiante 23: 1.23

Mejor calificacion: 
Estudiante 19: 9,87 
Calificacion mas baja: 
Estudiante 1: 0,17
BUILD SUCCESSFUL (total time: 0 seconds)
 */