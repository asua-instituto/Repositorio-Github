/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author espmi
 */
public class Test {

    public static final Scanner input = new Scanner (System.in);
       
    public static void mostarObjectos (Producto p,ProductoFresco pf,ProductoRefrigerado pr,ProductoCongelado pc) {
        System.out.println("--- Datos de Producto1---");
        System.out.println(p.toString());
        System.out.println("--- Datos de Producto2---");
        System.out.println(pf.toString());
        System.out.println("--- Datos de Producto3---");
        System.out.println(pr.toString());
        System.out.println("--- Datos de Producto4---");
        System.out.println(pc.toString());
    }
    
    /**
     * Para contruir el [Producto4]
     * @param pf [El espacio vacio en el objecto producto4]
     */
    public static void pedirDatosProductoCongelado(ProductoCongelado pc) {
        boolean valido = false;
        System.out.println("--- Datos para el Producto4 ---");
        pedirDatosProducto(pc);
        do {
            try {
                System.out.println("Pon la [Temperatura de congelación]: ");
                pc.setTemperaturaCongelacion(input.nextDouble());
                input.nextLine(); // Limpiamos el salto de linea pendiente del nextDouble
                valido = true;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debes introducir un número válido (ej. -5.0).");
                input.nextLine(); // Limpiamos el dato incorrecto en memoria.
            }
        } while (!valido);
    }
    /**
     * Para contruir el [Producto3]
     * @param pr [El espacio vacio en el objecto producto3]
     */
    public static void pedirDatosProductoRefrigerado (ProductoRefrigerado pr) {
        System.out.println("--- Datos para el Producto3 ---");
        pedirDatosProducto(pr);
        System.out.println("Pon la [Codigo del Organismo], El formato es (COD-0000): ");
        pr.setCodigoOrganismo(input.nextLine());
        System.out.println("pon el [Estado de Supervición Alimentaria]: ej. En-revision o Aprobado");
        pr.setSupervisionAlimentaria(input.nextLine());
        input.nextLine(); // Limpiamos el salto de linea pendiente
    }
    /**
     * Para contruir el [Producto2]
     * @param pf [El espacio vacio en el objecto producto1]
     */
    public static void pedirDatosProductoFresco (ProductoFresco pf) {
        System.out.println("--- Datos para el Producto2 ---");
        pedirDatosProducto(pf);
        System.out.println("Pon la [Fecha de envasado], El formato es (xx-xx-xxxx): ");
        pf.setFechaEnvasado(input.nextLine());
        System.out.println("pon el [País de origen]:");
        pf.setPaisOrigen(input.nextLine());
        input.nextLine(); // Limpiamos el salto de linea pendiente
    }
    /**
     * Para contruir el [Producto1]
     * @param p [El espacio vacio en el objecto producto1]
     */
    public static void pedirDatosProducto (Producto p) {
        System.out.println("Pon la [Fecha de caducidad], El formato es (xx-xx-xxxx): ");
        p.setFechaCaducidad(input.nextLine());
        System.out.println("pon el [Numero de lote], El formato es (): L-xxxx");
        p.setNumeroLote(input.nextLine());
    }
    
    
    public static void main(String[] args) {
        // Creamos los objectos.
        Producto producto1 = new Producto();
        ProductoFresco producto2 = new ProductoFresco();
        ProductoRefrigerado producto3 = new ProductoRefrigerado();
        ProductoCongelado producto4 = new ProductoCongelado();
        
        // Pedimos los datos al usuario para agregarlos a los objectos.
        pedirDatosProducto(producto1);
        pedirDatosProductoFresco(producto2);
        pedirDatosProductoRefrigerado(producto3);
        pedirDatosProductoCongelado(producto4);
        
        // Mostramos por pantalla los objectos.
        mostarObjectos(producto1, producto2, producto3, producto4);
    }
}
