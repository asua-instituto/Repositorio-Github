/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio23;

/**
 *
 * @author espmi
 */
public class Taxi extends Vehiculo {

    // Atributo especifico de Taxi
    private int numeroLicencia;

    // Constructor por defecto
    public Taxi() {
        super(); // todos los datos de Vehiculo
        this.numeroLicencia = 0;
    }

    // Constructor parametrizado
    public Taxi(String ma, String mo, float po, int nl) {
        super(ma, mo, po); // settering los datos de Vehiculo
        this.numeroLicencia = nl;
    }

    // getter y setter de la clase en especifico
    public void setNumeroLicencia(int nl) {
        this.numeroLicencia = nl;
    }

    public int getNumeroLicencia() {
        return this.numeroLicencia;
    }

    // toString de la clase en especifico
    public String toString() {
        return super.toString() + "\n"
                + "Numero de Licencia: " + this.numeroLicencia;
    }
}
