/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

import java.util.Scanner;
/**
 *
 * @author espmi
 */
public class Test {

    private static final Scanner input = new Scanner(System.in);

    public static Examen crearExamen(int numeroExamen) {
        System.out.println("\n--- Datos del Examen " + numeroExamen + " ---");
        String asignatura = pedirTexto("Introduce el nombre de la asignatura: ");
        String aula = pedirTexto("Introduce el aula: ");

        int dia = pedirDia();
        int mes = pedirMes();
        int anio = pedirAnio();
        Fecha fecha = new Fecha(dia, mes, anio);

        int hora = pedirHora();
        int minuto = pedirMinuto();
        Hora objHora = new Hora(hora, minuto);

        return new Examen(asignatura, aula, fecha, objHora);
    }

    public static void mostrarExamen(Examen examen, int numeroExamen) {
        System.out.println("Examen " + numeroExamen + " -> "
                + "Asignatura: " + examen.getAsignatura()
                + " | Aula: " + examen.getAula()
                + " | Fecha: " + examen.getFecha().toString()
                + " | Hora: " + examen.getHora().toString());
    }

    public static int pedirDia() {
        int dia;
        do {
            dia = pedirEntero("Introduce el día (1-31): ");
            if (dia < 1 || dia > 31) {
                System.out.println("Error: El día debe estar entre 1 y 31.");
            }
        } while (dia < 1 || dia > 31);
        return dia;
    }

    public static int pedirMes() {
        int mes;
        do {
            mes = pedirEntero("Introduce el mes (1-12): ");
            if (mes < 1 || mes > 12) {
                System.out.println("Error: El mes debe estar entre 1 y 12.");
            }
        } while (mes < 1 || mes > 12);
        return mes;
    }

    public static int pedirAnio() {
        int anio;
        do {
            anio = pedirEntero("Introduce el año (1900-2016): ");
            if (anio < 1900 || anio > 2016) {
                System.out.println("Error: El año debe estar entre 1900 y 2016.");
            }
        } while (anio < 1900 || anio > 2016);
        return anio;
    }

    public static int pedirHora() {
        int hora;
        do {
            hora = pedirEntero("Introduce la hora (0-23): ");
            if (hora < 0 || hora > 23) {
                System.out.println("Error: La hora debe estar entre 0 y 23.");
            }
        } while (hora < 0 || hora > 23);
        return hora;
    }

    public static int pedirMinuto() {
        int minuto;
        do {
            minuto = pedirEntero("Introduce el minuto (0-60): ");
            if (minuto < 0 || minuto > 60) {
                System.out.println("Error: El minuto debe estar entre 0 y 60.");
            }
        } while (minuto < 0 || minuto > 60);
        return minuto;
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

    public static void main(String[] args) {
        Examen examen1 = crearExamen(1);
        Examen examen2 = crearExamen(2);
        Examen examen3 = crearExamen(3);

        System.out.println("\n--- INFORMACIÓN DE LOS EXÁMENES ---");
        mostrarExamen(examen1, 1);
        mostrarExamen(examen2, 2);
        mostrarExamen(examen3, 3);
    }
}