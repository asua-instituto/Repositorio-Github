/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio32;

import java.util.Scanner;

/**
 *
 * @author espmi
 */
public class Ejercicio32 {

    public static final Scanner input = new Scanner(System.in);

    /**
     * Suma dos números enteros de forma recursiva.
     *
     * @param a Primer número.
     * @param b Segundo número (se va reduciendo hasta llegar a 0).
     * @return La suma de a y b.
     */
    public static int suma(int a, int b) {
        if (b == 0) {
            return a;
        } else if (b > 0) {
            return 1 + suma(a, b - 1);
        } else {
            return -1 + suma(a, b + 1);
        }
    }

    public static void main(String[] args) {
        System.out.print("Introduce el número a: ");
        int a = input.nextInt();

        System.out.print("Introduce el número b: ");
        int b = input.nextInt();

        int resultado = suma(a, b);
        System.out.println(a + " + " + b + " = " + resultado);
    }
}
