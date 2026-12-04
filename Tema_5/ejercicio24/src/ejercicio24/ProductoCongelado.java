/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24;

/**
 *
 * @author espmi
 */
public class ProductoCongelado extends Producto {

    // Atributos temperatura de congelación
    private double temperaturaCongelacion;

    // Constructor por defecto
    public ProductoCongelado() {
        super();
        this.temperaturaCongelacion = 0.00f;
    }

    // Constructor parametrizado
    public ProductoCongelado(String fc, String nl, double tc) {
        super(fc, nl);
        this.temperaturaCongelacion = tc;
    }

    // getter y setter
    public void setTemperaturaCongelacion(double tc) {
        this.temperaturaCongelacion = tc;
    }

    public double getTemperaturaCongelacion() {
        return this.temperaturaCongelacion;
    }

    // toString
    public String toString() {
        return super.toString() 
                + "\nTemperatura de congelación: " + this.temperaturaCongelacion;
    }
}