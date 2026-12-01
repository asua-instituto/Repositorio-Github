package ejercicio21;

import java.util.Scanner;

public class Operaciones {

    public static final Scanner input = new Scanner(System.in);

    public static int mostrarOpciones() {
        System.out.println("\n--- Cajero Automático ---");
        System.out.println("1.- Crear cuenta vacía.");
        System.out.println("2.- Crear cuenta con saldo inicial.");
        System.out.println("3.- Ingresar dinero.");
        System.out.println("4.- Sacar dinero.");
        System.out.println("5.- Ver saldo.");
        System.out.println("6.- Salir.");
        System.out.print("Selecciona la opción: ");
        return input.nextInt();
    }

    public static CuentaClave ejecutarOpcion(int operacion, CuentaClave cuenta) {
        switch (operacion) {
            case 1:
                System.out.println("--- Creando cuenta vacía... ---");
                System.out.print("Introduce la clave para la cuenta (sin espacios): ");
                String clave1 = input.next();

                cuenta = new CuentaClave(clave1);
                cuenta.setOpeValidas(1);
                System.out.println("La cuenta ha sido creada con saldo 0.0 €.");
                break;

            case 2:
                float cantidadInicial;
                do {
                    System.out.print("¿Qué cantidad inicial quieres en la cuenta?: ");
                    cantidadInicial = input.nextFloat();
                    if (cantidadInicial <= 0) {
                        System.out.println("¡Error! El importe debe ser mayor que 0.");
                    }
                } while (cantidadInicial <= 0);

                System.out.print("Introduce la clave para la cuenta (sin espacios): ");
                String clave2 = input.next();

                cuenta = new CuentaClave(cantidadInicial, clave2);
                cuenta.setOpeValidas(1);
                System.out.println("Cuenta creada. Saldo inicial: " + cuenta.getSaldo() + " €");
                break;

            case 3:
                if (cuenta == null) {
                    System.out.println("¡Error! Primero debes crear una cuenta (opción 1 o 2).");
                } else {
                    float ingreso;
                    do {
                        System.out.print("¿Cuánto dinero quieres ingresar?: ");
                        ingreso = input.nextFloat();
                        if (ingreso <= 0) {
                            System.out.println("¡Error! La cantidad a ingresar debe ser positiva.");
                            cuenta.setEntErroneas(cuenta.getEntErroneas() + 1);
                        }
                    } while (ingreso <= 0);

                    cuenta.ingresar(ingreso);
                    System.out.println("Has ingresado " + ingreso + " €. Saldo actual: " + cuenta.getSaldo() + " €");
                }
                break;

            case 4:
                if (cuenta == null) {
                    System.out.println("¡Error! Primero debes crear una cuenta (opción 1 o 2).");
                } else {
                    float extraer;
                    do {
                        System.out.print("¿Cuánto dinero quieres sacar?: ");
                        extraer = input.nextFloat();
                        if (extraer <= 0) {
                            System.out.println("¡Error! La cantidad a retirar debe ser positiva.");
                            cuenta.setEntErroneas(cuenta.getEntErroneas() + 1);
                        }
                    } while (extraer <= 0);

                    // Si no hay saldo suficiente, no hace nada ni muestra aviso
                    cuenta.extraer(extraer);
                    System.out.println("Saldo actual: " + cuenta.getSaldo() + " €");
                }
                break;

            case 5:
                if (cuenta == null) {
                    System.out.println("¡Error! Primero debes crear una cuenta (opción 1 o 2).");
                } else {
                    cuenta.setOpeValidas(cuenta.getOpeValidas() + 1);
                    System.out.println("Tienes en la cuenta: " + cuenta.getSaldo() + " €");
                }
                break;

            case 6:
                System.out.println("--- Saliendo del cajero ---");
                if (cuenta != null) {
                    System.out.println("--- Resumen de tu cuenta en el banco ---");
                    System.out.println(cuenta.toString());
                } else {
                    System.out.println("No se llegó a crear ninguna cuenta.");
                }
                break;

            default:
                System.out.println("Opción no válida. Elige un número del 1 al 6.");
                if (cuenta != null) {
                    cuenta.setEntErroneas(cuenta.getEntErroneas() + 1);
                }
                break;
        }
        return cuenta;
    }
}