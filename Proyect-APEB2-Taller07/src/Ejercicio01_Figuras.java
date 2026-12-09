import java.util.Scanner;

/**
 * Ejercicio 01: "Con el objetivo practicar el uso del ciclo repetitivo for, se propone que dado un límite, se 
 * presenten las siguientes figuras. Por ejemplo si el límite es 4:

Figura 1:

*
**
***
****
Figura 2:

     *
    ***
   *****
  *******
Figura 3:

     *
    ***
   *****
  *******
   *****
    ***
     *"
 * @author NombreAutor
 * @version 1.0
 */

public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Ingrese limite: ");
        lim = tcl.nextInt();
        System.out.print("\nFig. 1:\n");
        for (int i = 1; i <= lim; i++) { //Iteraciones de filas
            for (int j = 1; j <= i; j++) { //Iteraciones de columnas
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.print("\nFig. 2:\n");
        for (int i = 1; i <= lim; i++) { //Iteraciones de filas
            for (int j = 1; j <= i; j++) { //Iteraciones de espacios
                
            }
            for (int j = 0; j < 10; j++) { //Iteraciones de asteriscos
                
            }
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */