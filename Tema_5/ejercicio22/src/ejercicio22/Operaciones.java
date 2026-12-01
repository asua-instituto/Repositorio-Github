package ejercicio22;

import java.util.Scanner;

/**
 *
 * @author espmi
 */
public class Operaciones {

    public static final Scanner input = new Scanner(System.in);

    public static int mostrarOpciones() {
        System.out.println("\n--- Bienvenido a la Tienda de Mascotas ---");
        System.out.println("1. Ver el catálogo de productos de nuestra tienda");
        System.out.println("2. Comprar un producto");
        System.out.println("3. Salir");
        System.out.print("Selecciona la opción: ");
        return input.nextInt();
    }

    public static boolean comprobarStock(Tienda producto, int cantidadElegida) {
        return producto.getStock() >= cantidadElegida;
    }

    public static void ejecutarOpciones(Tienda mascota1, Tienda mascota2, Tienda mascota3) {
        float totalCompra = 0; // Aquí vamos sumando lo que gasta el cliente
        boolean salir = false; // Para controlar cuando salir del bucle

        do {
            int opc = mostrarOpciones(); // Pedimos la opción en cada vuelta del bucle

            switch (opc) {
                case 1:
                    System.out.println("\n--- Catálogo ---");
                    System.out.println(mascota1.toString() + "\n"
                            + mascota2.toString() + "\n"
                            + mascota3.toString());
                    break;

                case 2:
                    input.nextLine(); // Limpiamos el "Enter" que dejó nextInt()
                    System.out.print("¿Qué producto quieres comprar? (Escribe el nombre del producto): ");
                    String nombreElegido = input.nextLine();

                    // Buscamos a cuál de los 3 objetos corresponde ese nombre
                    Tienda productoElegido = null;
                    if (nombreElegido.equalsIgnoreCase(mascota1.getNombre())) {
                        productoElegido = mascota1;
                    } else if (nombreElegido.equalsIgnoreCase(mascota2.getNombre())) {
                        productoElegido = mascota2;
                    } else if (nombreElegido.equalsIgnoreCase(mascota3.getNombre())) {
                        productoElegido = mascota3;
                    } else {
                        System.out.println("No tenemos productos en nuestra tienda llamados: " + nombreElegido);
                    }

                    // Si el usuario ha puesto correctamente el nombre, le pedimos las unidades
                    if (productoElegido != null) {
                        System.out.print("¿Qué cantidad de " + productoElegido.getNombre() + " quieres?: ");
                        int cantidadElegida = input.nextInt();

                        if (cantidadElegida <= 0) {
                            System.out.println("Tiene que ser mayor de 0.");
                        } else if (comprobarStock(productoElegido, cantidadElegida)) {
                            // Hay stock disponible: actualizamos stock y sumamos al total
                            productoElegido.setStock(productoElegido.getStock() - cantidadElegida);
                            totalCompra += productoElegido.getPrecio() * cantidadElegida;
                            System.out.println("Tu compra ha sido realizada.");

                            // Preguntamos si desea comprar otro producto o salir
                            System.out.print("¿Deseas volver a comprar otro producto (1) o salir (2)?: ");
                            int respuesta = input.nextInt();

                            if (respuesta == 2) {
                                System.out.println("Saliendo de la tienda...");
                                salir = true;
                            }
                        } else {
                            // No hay stock suficiente: avisamos y mostramos unidades restantes
                            System.out.println("Error: No hay stock suficiente en este producto.");
                            System.out.println("Unidades restantes de " + productoElegido.getNombre() + ": " + productoElegido.getStock());
                        }
                    }
                    break;

                case 3:
                    System.out.println("Saliendo de la tienda...");
                    salir = true;
                    break;

                default:
                    System.out.println("Opción no válida. Por favor, elige 1, 2 o 3.");
            }

        } while (!salir);

        // Por último mostramos el importe total de la compra
        System.out.println("\n-----------------------------------------");
        System.out.println("El importe total de tu compra es: " + totalCompra + " €");
        System.out.println("-----------------------------------------");
    }
}


