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
        System.out.print("Fig. 1:\n\n");
        for (int i = 1; i <= lim; i++) { //Iteraciones de filas
            for (int j = 1; j <= i; j++) { //Iteraciones de columnas
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.print("Fig. 2:\n\n");
        for (int i = 1; i <= lim; i++) { //Iteraciones de filas
            for (int j = 1; j <= lim - i + 2; j++) { //Iteraciones de espacios
                System.out.print(" ");
            }
            System.out.print("*");
            for (int j = 1; j < i; j++) { //Iteraciones de asteriscos
                System.out.print("**");
            }
            System.out.println("");
        }
        
        for (int i = 1; i <= lim; i++) { //filas
            for (int j = 1; j <= lim - i; j++) { //espacios
                System.out.print(" ");
            }
            System.out.print("*");
            for (int j = 1; j < i; j++) { //astr
                System.out.print("**");
            }
            System.out.println("");
        }
        
        
        System.out.print("Fig. 3:\n\n");
        for (int i = 1; i <= lim; i++) { //Iteraciones de filas
            for (int j = 1; j <= lim - i + 2; j++) { //Iteraciones de espacios
                System.out.print(" ");
            }
            System.out.print("*");
            for (int j = 1; j < i; j++) { //Iteraciones de asteriscos
                System.out.print("**");
            }
            System.out.println("");
        }
        for (int i = 1; i <= lim - 1; i++) { //Iteraciones de filas
            for (int j = 1; j <= i + 2; j++) { //Iteraciones de espacios
                System.out.print(" ");
            }
            System.out.print("*");
            for (int j = lim - 1; j > i; j--) { //Iteraciones de asteriscos
                System.out.print("**");
            }
            System.out.println("");
        }
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */