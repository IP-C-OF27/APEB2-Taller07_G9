import java.util.Scanner;
/**
 * Ejercicio 06: "Analice el siguiente código
Scanner entrada = new Scanner(System.in);
String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", 
"Jennifer", "Alcides"};
String inicial;
boolean bandera = true;
while(bandera){
    System.out.println("Ingrese una letra");
    inicial = entrada.nextLine();
 }"
Modifique el ciclo repetitivo para que salga del mismo, cuando el usuario 
ingrese por teclado una letra que coincida con la primera letra de los 
"nombres" contenidos en el arreglo estudiantes . Debe usar un ciclo repetitivo 
para recorrer el arreglo estudiantes , y no quemar de forma constante dichos 
iniciales, imagine que los estudiantes podrían contener millones de nombres,por
lo que fijar iniciales, es ineficiente.
 * @author Kenny Gualan, Tamara Fernandez.
 * @version 1.0
 */
public class Ejercicio06_CicloRepetitivo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        String[] estudiantes = {"Kimberly", "Hogan", "Teresa", "Luis", "Mark", "Jennifer", "Alcides"};
        String inicial;
        boolean bandera = true;
        while(bandera){
            System.out.println("Ingrese una letra");
            inicial = entrada.next();
            for (String estudiante : estudiantes) {
                if (inicial.charAt(0) == estudiante.charAt(0)) {
                    bandera= false;
                }
            }
        }  
    }
}
/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese una letra
o
Ingrese una letra
p
Ingrese una letra
l
Ingrese una letra
A
BUILD SUCCESSFUL (total time: 6 seconds)
 */