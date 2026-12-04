/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24;

/**
 *
 * @author espmi
 */
public class ProductoFresco extends Producto {

    // Atributos
    private String fechaEnvasado;
    private String paisOrigen;

    // Constructor por defecto
    public ProductoFresco() {
        super();
        this.fechaEnvasado = "00-00-0000";
        this.paisOrigen = "España";
    }

    // Constructor parametrizado
    public ProductoFresco(String fc, String nl, String fe, String po) {
        super(fc, nl);
        this.fechaEnvasado = fe;
        this.paisOrigen = po;
    }

    // getter y setter
    public void setFechaEnvasado(String fe) {
        this.fechaEnvasado = fe;
    }

    public void setPaisOrigen(String po) {
        this.paisOrigen = po;
    }

    public String getFechaEnvasado() {
        return this.fechaEnvasado;
    }

    public String getPaisOrigen() {
        return this.paisOrigen;
    }

    // toString
    public String toString() {
        return super.toString() 
                + "\nFecha de envasado: " + this.fechaEnvasado
                + "\nPaís de origen: " + this.paisOrigen;
    }
}
