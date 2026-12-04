/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio23;

/**
 *
 * @author espmi
 */
public class Autobus extends Vehiculo {

    // Atributo especifico de Taxi
    private int numeroPlazas;

    // Constructor por defecto
    public Autobus() {
        super(); // todos los datos de Vehiculo
        this.numeroPlazas = 0;
    }

    // Constructor parametrizado
    public Autobus(String ma, String mo, float po, int np) {
        super(ma, mo, po); // settering los datos de Vehiculo
        this.numeroPlazas = np;
    }

    // getter y setter de la clase en especifico
    public void setNumeroPlazas(int np) {
        this.numeroPlazas = np;
    }

    public int getNumeroPlazas() {
        return this.numeroPlazas;
    }

    // toString de la clase en especifico
    public String toString() {
        return super.toString() + "\n"
                + "Numero de Licencia: " + this.numeroPlazas;
    }
}
