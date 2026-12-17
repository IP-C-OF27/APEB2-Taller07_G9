import java.util.Scanner;
import java.util.Arrays;

/**
 * Ejercicio 03: "Genera una aplicación que permita ingresar valores a un arreglo de cadenas. El arreglo almacena el
 * número de elementos que el usuario lo disponga. Se puede plantear el escenario que se ingresen nombres de marcas de
 * vehículos.
 *
 * Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe permitir ingresar ese número de elementos.
 *
 * Considerar las siguientes excepciones, no se contabilizan dentro del número de elementos, marcas que empiecen con 
 * las letras A, C, T."
 * @author Kenny Gualan, Tamara Fernandez.
 * @version 1.0
 */

public class Ejercicio03_MarcasVehiculos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        
        int tamanio;
        String marca;
        
        System.out.print("Ingrese cant. de marcas: ");
        tamanio = tcl.nextInt();
        
        String marcas[] = new String[tamanio];
        
        for (int i = 0; i < marcas.length; i++) {
            while (true) {                
                System.out.print("Deme marca: ");
                marca = tcl.next();
                
                char inicial = marca.charAt(0);
                
                if (inicial != 'A' && inicial != 'C' && inicial != 'T') 
                    break;
                else
                    System.out.println("Error: marca no valida.");
            }
            marcas [i] = marca;
        }
        
        System.out.println("\n----------- INGRESOS EXCITOSOS! -----------\nLas marcas ingresadas son:\n" + Arrays.toString(marcas));
        /*for (String marca1 : marcas) {
            System.out.println(marca1);
        }*/
    }
}

/**
 * *
 * EVIDENCIA DEL RUN: 
 * run:
Ingrese cant. de marcas: 3
Deme marca: Toyota
Error: marca no valida.
Deme marca: Mazda
Deme marca: Suzuki
Deme marca: Kia

----------- INGRESOS EXCITOSOS! -----------
Las marcas ingresadas son:
[Mazda, Suzuki, Kia]
BUILD SUCCESSFUL (total time: 27 seconds)
 */
