/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete1;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo044 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Declarar y generar arreglos en Java

        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        // arreglo de tipo entero
        int[] arreglo1 = new int[5];
        int suma = 0;
        String acumulador = "";
        double promedio;
        int valor;
        // System.out.println(arreglo1.length);
        // arreglo1[2] = 1000;

        for (int i = 0; i < arreglo1.length; i++) {
            System.out.println("Ingrese un valor por favor: ");
            valor = entrada.nextInt();
            if (valor > 60) {
                System.out.println("El valor supera 60, se te asignara "
                        + "el numero 17");
                valor = 17;
            } else {
                while (valor <= 18) {
                    System.out.println("Valor no valido. Ingrese otro numero");
                    valor = entrada.nextInt();

                    if (valor > 60) {
                        System.out.println("El valor supera 60, se te asignara "
                                + "el nuemero 17.");
                    }

                }
            }

            arreglo1[i] = valor;

        }

        for (int i = 0; i < arreglo1.length; i++) {
            suma = suma + arreglo1[i];
            acumulador = String.format("%sSubíndice o Índice %d, "
                    + "con valor %d\n",
                    acumulador, i, arreglo1[i]);
        }

        promedio = (double) suma / arreglo1.length;

        /*
        El (double) funciona para cambiar el tipo de la variable, segun lo que 
        necesites presentar o usar.
         */
        acumulador = String.format("%sLa suma total es: %d\n",
                acumulador, suma);

        acumulador = String.format("%sEl pomedio es: %.2f\n",
                acumulador, promedio);

        System.out.printf("%s\n",
                acumulador);

    }

}
