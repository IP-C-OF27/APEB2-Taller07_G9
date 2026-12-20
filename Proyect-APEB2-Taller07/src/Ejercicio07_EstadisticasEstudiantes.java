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
        
        for (int i = 0; i < promedEstudiantes.length; i++) {
            promedEstudiantes[i] = rand.nextInt(1001) / 100.0; //Usar .0 para obtener resultado decimal
            promedCiclo += promedEstudiantes[i];
        }
        promedCiclo /= promedEstudiantes.length;
        
        System.out.printf("%s %.2f\n", Arrays.toString(promedEstudiantes), promedCiclo);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
