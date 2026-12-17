/**
 * Ejercicio 01: "Dado el arreglo; determinar cuantos elementos están arriba de 
 * la media aritmética y cuantos están por debajo de la media aritmética.."
 * int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 * @author Kenny Gualan, Tamara Fernandez.
 * @version 1.0
 */

public class Ejercicio04_MediaAritmetica {
    public static void main(String[] args) {
        int[] arreglo ={1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int sumatoria = 0,conteoSup= 0,conteoInf = 0;double media=0;
        for (int i : arreglo) {
            sumatoria+=i;
        }
        media= sumatoria/arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] > media) 
                conteoSup++;
                else
                conteoInf++;
        }
        System.out.println("Por arriba de "+ media+ " hay: "+conteoSup);
        System.out.println("Por abajo de "+ media+ " hay: "+conteoInf);
    }
        }
            
      

/***
 * EVIDENCIA DEL RUN:
Por arriba de 9.0 hay: 8
Por abajo de 9.0 hay: 5
BUILD SUCCESSFUL (total time: 1 second)
 */