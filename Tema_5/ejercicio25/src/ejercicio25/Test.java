/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25;

import java.util.Scanner;

/**
 *
 * @author espmi
 */
public class Test {

    private static final Scanner input = new Scanner(System.in);

    public static void ejecutarMenu(Servidor servidor, Portatil portatil) {
        boolean servidorCreado = false;
        boolean portatilCreado = false;
        int opcion;

        do {
            mostrarMenu();
            opcion = pedirEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    servidor = crearServidor();
                    servidorCreado = true;
                    System.out.println("Servidor creado correctamente.");
                    break;
                case 2:
                    portatil = crearPortatil();
                    portatilCreado = true;
                    System.out.println("Portátil creado correctamente.");
                    break;
                case 3:
                    mostrarEquipos(servidor, portatil, servidorCreado, portatilCreado);
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Inténtalo de nuevo.");
            }
        } while (opcion != 4);
    }

    public static void mostrarMenu() {
        System.out.println("\n--- GESTIÓN DE ORDENADORES ---");
        System.out.println("1. Crear Servidor");
        System.out.println("2. Crear Portátil");
        System.out.println("3. Mostrar equipos creados");
        System.out.println("4. Salir");
    }

    public static void mostrarEquipos(Servidor s, Portatil p, boolean servidorCreado, boolean portatilCreado) {
        System.out.println("\n--- Equipos creados ---");
        if (!servidorCreado && !portatilCreado) {
            System.out.println("No se ha creado ningún equipo todavía.");
        } else {
            if (servidorCreado) {
                System.out.println(s);
            } else {
                System.out.println("Servidor: (aún no creado)");
            }

            if (portatilCreado) {
                System.out.println(p);
            } else {
                System.out.println("Portátil: (aún no creado)");
            }
        }
    }

    // --- MÉTODOS PARA CREAR LOS OBJETOS ---
    public static Servidor crearServidor() {
        System.out.println("\n--- Datos del Servidor ---");
        int ram = pedirRam();
        int disco = pedirDiscoDuro();
        String procesador = elegirProcesador();
        String grafica = pedirTexto("Introduce el modelo de tarjeta gráfica: ");
        double precio = pedirPrecio();

        double monitor = pedirTamanoMonitor();
        String teclado = pedirTexto("Introduce el modelo de teclado: ");
        String raton = pedirTexto("Introduce el modelo de ratón: ");

        return new Servidor(ram, disco, procesador, grafica, precio, monitor, teclado, raton);
    }

    public static Portatil crearPortatil() {
        System.out.println("\n--- Datos del Portátil ---");
        int ram = pedirRam();
        int disco = pedirDiscoDuro();
        String procesador = elegirProcesador();
        String grafica = pedirTexto("Introduce el modelo de tarjeta gráfica: ");
        double precio = pedirPrecio();

        String marca = pedirTexto("Introduce la marca del portátil: ");
        double pantalla = pedirDoublePositivo("Introduce el tamaño de la pantalla (pulgadas): ");
        double peso = pedirDoublePositivo("Introduce el peso del portátil (kg): ");

        return new Portatil(ram, disco, procesador, grafica, precio, marca, pantalla, peso);
    }

    // --- MÉTODOS DE VALIDACIÓN ---
    public static int pedirRam() {
        int ram;
        do {
            ram = pedirEntero("Introduce la cantidad de memoria RAM (GB): ");
            if (ram <= 0) {
                System.out.println("Error: La memoria RAM debe ser mayor que 0.");
            }
        } while (ram <= 0);
        return ram;
    }

    public static int pedirDiscoDuro() {
        int disco;
        do {
            disco = pedirEntero("Introduce la capacidad del disco duro en GB (múltiplo de 5): ");
            if (disco <= 0 || disco % 5 != 0) {
                System.out.println("Error: La capacidad debe ser mayor que 0 y múltiplo de 5.");
            }
        } while (disco <= 0 || disco % 5 != 0);
        return disco;
    }

    public static String elegirProcesador() {
        int opcion;
        do {
            System.out.println("Elige el modelo de procesador:");
            System.out.println("  1. Intel Core i5");
            System.out.println("  2. Intel Core i7");
            System.out.println("  3. Intel Core i9");
            System.out.println("  4. AMD Ryzen 5");
            System.out.println("  5. AMD Ryzen 7");
            System.out.println("  6. Intel Xeon");
            opcion = pedirEntero("Opción (1-6): ");

            switch (opcion) {
                case 1:
                    return "Intel Core i5";
                case 2:
                    return "Intel Core i7";
                case 3:
                    return "Intel Core i9";
                case 4:
                    return "AMD Ryzen 5";
                case 5:
                    return "AMD Ryzen 7";
                case 6:
                    return "Intel Xeon";
                default:
                    System.out.println("Error: Debes elegir una opción válida (1-6).");
            }
        } while (true);
    }

    public static double pedirPrecio() {
        double precio;
        do {
            precio = pedirDouble("Introduce el precio (€): ");
            if (precio <= 0) {
                System.out.println("Error: El precio debe ser mayor que 0.");
            }
        } while (precio <= 0);
        return precio;
    }

    public static double pedirTamanoMonitor() {
        double tamano;
        do {
            tamano = pedirDouble("Introduce el tamaño del monitor en pulgadas (mayor que 14): ");
            if (tamano <= 14) {
                System.out.println("Error: El tamaño del monitor debe ser mayor que 14 pulgadas.");
            }
        } while (tamano <= 14);
        return tamano;
    }

    public static String pedirTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = input.nextLine();
            if (texto.equals("")) {
                System.out.println("Error: Este campo no puede estar vacío.");
            }
        } while (texto.equals(""));
        return texto;
    }

    public static int pedirEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes introducir un número entero válido.");
            }
        }
    }

    public static double pedirDouble(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Double.parseDouble(input.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Debes introducir un número decimal válido.");
            }
        }
    }

    public static double pedirDoublePositivo(String mensaje) {
        double valor;
        do {
            valor = pedirDouble(mensaje);
            if (valor <= 0) {
                System.out.println("Error: El valor debe ser mayor que 0.");
            }
        } while (valor <= 0);
        return valor;
    }

    public static void main(String[] args) {
        Servidor servidor = new Servidor();
        Portatil portatil = new Portatil();
        ejecutarMenu(servidor, portatil);
    }

}
