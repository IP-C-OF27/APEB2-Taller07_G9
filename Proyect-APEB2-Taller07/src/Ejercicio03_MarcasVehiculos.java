import java.util.Arrays;
import java.util.Scanner;

/**
 * Ejercicio 01: "Texto del enunciado del ejercicio/problema...."
 *
 * @author Kenny Gualan, Tamara Fernandez.
 * @version 1.0
 */
public class Ejercicio03_MarcasVehiculos {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        //Sintaxis:
        //DECLARACION DEL ARREGLO    INICIALIZACION DEL ARREGLO
        //tipoArreglo nombArr [] = new tipoArreglo [cantidadValores]
        int cont = 0, lim;
        System.out.print("Deme limite: ");
        lim = tcl.nextInt();
        String marcas[] = new String[lim];
        String marca;
        while (cont < lim) {
            while (true) {
                System.out.print("Deme una marca: ");
                marca = tcl.next();
                if (marca.charAt(0) != 'A' && marca.charAt(0) != 'C' && marca.charAt(0) != 'T') {
                    break;
                }   
            }
            marcas [cont] = marca;
            cont++;
        }
        System.out.println("MARCAS INGRESADAS: " + Arrays.toString(marcas));
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
