/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25;

/**
 *
 * @author espmi
 */
public class Portatil extends Ordenador {

    private String marca;
    private double tamanoPantalla;
    private double peso;

    public Portatil() {
        super();
    }

    public Portatil(int mr, int cd, String mp, String mg, double pr, String mar, double tp, double pes) {
        super(mr, cd, mp, mg, pr);
        this.marca = mar;
        this.tamanoPantalla = tp;
        this.peso = pes;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String mar) {
        this.marca = mar;
    }

    public double getTamanoPantalla() {
        return this.tamanoPantalla;
    }

    public void setTamanoPantalla(double tp) {
        this.tamanoPantalla = tp;
    }

    public double getPeso() {
        return this.peso;
    }

    public void setPeso(double pes) {
        this.peso = pes;
    }

    @Override
    public String toString() {
        return "[PORTÁTIL] " + super.toString()
                + " | Marca: " + marca
                + " | Pantalla: " + tamanoPantalla 
                + " | Peso: " + peso + " kg";
    }
}
