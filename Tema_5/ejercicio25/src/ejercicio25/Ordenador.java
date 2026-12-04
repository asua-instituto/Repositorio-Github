/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25;

/**
 *
 * @author espmi
 */
public class Ordenador {
    private int memoriaRam;
    private int capacidadDiscoDuro;
    private String modeloProcesador;
    private String modeloTarjetaGrafica;
    private double precio;

    public Ordenador() {
    }

    public Ordenador(int mr, int cd, String mp, String mg, double pr) {
        this.memoriaRam = mr;
        this.capacidadDiscoDuro = cd;
        this.modeloProcesador = mp;
        this.modeloTarjetaGrafica = mg;
        this.precio = pr;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int mr) {
        this.memoriaRam = mr;
    }

    public int getCapacidadDiscoDuro() {
        return this.capacidadDiscoDuro;
    }

    public void setCapacidadDiscoDuro(int cd) {
        this.capacidadDiscoDuro = cd;
    }

    public String getModeloProcesador() {
        return this.modeloProcesador;
    }

    public void setModeloProcesador(String mp) {
        this.modeloProcesador = mp;
    }

    public String getModeloTarjetaGrafica() {
        return this.modeloTarjetaGrafica;
    }

    public void setModeloTarjetaGrafica(String mg) {
        this.modeloTarjetaGrafica = mg;
    }

    public double getPrecio() {
        return this.precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "RAM: " + this.memoriaRam + " GB"
                + " | Disco duro: " + this.capacidadDiscoDuro + " GB"
                + " | Procesador: " + this.modeloProcesador
                + " | Tarjeta gráfica: " + this.modeloTarjetaGrafica
                + " | Precio: " + this.precio + " €";
    }
}