/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24;

/**
 *
 * @author espmi
 */
public class Producto {

    // Atributos
    private String fechaCaducidad;
    private String numeroLote;

    // Constructor por defecto
    public Producto() {
        this.fechaCaducidad = "00-00-0000";
        this.numeroLote = "Lote-0000";
    }

    // Constructor parametrizado
    public Producto(String fc, String nl) {
        this.fechaCaducidad = fc;
        this.numeroLote = nl;
    }

    // getter y setter
    public void setFechaCaducidad(String fc) {
        this.fechaCaducidad = fc;
    }

    public void setNumeroLote(String nl) {
        this.numeroLote = nl;
    }

    public String getFechaCaducidad() {
        return this.fechaCaducidad;
    }

    public String getNumeroLote() {
        return this.numeroLote;
    }

    // toString
    public String toString() {
        return "\nFecha de caducidad: " + this.fechaCaducidad
                + "\nNumero de lote: " + this.numeroLote;
    }

}
