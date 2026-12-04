/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio23;

import java.util.Scanner;

/**
 *
 * @author espmi
 */
public class Test {
    
    public static final Scanner input = new Scanner (System.in);

    public static void pedirDatosTaxi(Taxi t) {
        System.out.println("--- Datos para Taxi 2 ---");
        System.out.print("Introduce la Matricula: ");
        t.setMatricula(input.nextLine());
        
        System.out.print("Introduce el Modelo: ");
        t.setModelo(input.nextLine());
        
        System.out.print("Introduce la potenciaCV: ");
        t.setPotenciaCV(input.nextFloat());
        
        System.out.print("Introduce el Numero de Licencia: ");
        t.setNumeroLicencia(input.nextInt());
        
        input.nextLine(); // Limpiar el salto de línea pendiente en el Scanner
    }

    public static void pedirDatosAutobus(Autobus a) {
        System.out.println("--- Datos para Autobus 2 ---");
        System.out.print("Introduce la Matricula: ");
        a.setMatricula(input.nextLine());
        
        System.out.print("Introduce el Modelo: ");
        a.setModelo(input.nextLine());
        
        System.out.print("Introduce la potenciaCV: ");
        a.setPotenciaCV(input.nextFloat());
        
        System.out.print("Introduce el Numero de Plazas: ");
        a.setNumeroPlazas(input.nextInt());
        
        input.nextLine(); // Limpiar el salto de línea pendiente
    }

    public static void main(String[] args) {
        // Objetos con constructor parametrizado
        Taxi taxi = new Taxi("Mitsubara", "Toyota", 120.5f, 5);
        Autobus autobus = new Autobus("Yutoon", "Yuni", 350.0f, 50);

        // Objetos con constructor por defecto
        Taxi taxi2 = new Taxi();
        Autobus autobus2 = new Autobus();

        // Asignar valores usando los setters a través de nuestros métodos
        pedirDatosTaxi(taxi2);
        pedirDatosAutobus(autobus2);

        // Mostrar la información de cada objeto por pantalla
        System.out.println("\n--- INFORMACIÓN DE LOS VEHÍCULOS ---");
        System.out.println("Taxi 1:\n" + taxi.toString() + "\n");
        System.out.println("Autobus 1:\n" + autobus.toString() + "\n");
        System.out.println("Taxi 2:\n" + taxi2.toString() + "\n");
        System.out.println("Autobus 2:\n" + autobus2.toString());
        
    }
}
