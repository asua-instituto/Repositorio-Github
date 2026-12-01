/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio22;

/**
 *
 * @author espmi
 */
public class Tienda {
    // Atributos
    
    private String nombre;
    private float precio;
    private int stock;
    
    // Constructor por defecto:
    
    public Tienda () {
        this.nombre = "";
        this.precio = 0.0f;
        this.stock = 0;
    }
    
    // Constructor parametrizado:
    
    public Tienda (String no,float pr, int st) {
        this.nombre = no;
        this.precio = pr;
        this.stock = st;
    }
    
    // getter y setter
    
    public void setNombre (String no) {
        this.nombre = no;
    }
    public void setPrecio (float pr) {
        this.precio = pr;
    }
    public void setStock (int st) {
        this.stock = st;
    }
    
    public String getNombre () {
        return this.nombre;
    }
    public float getPrecio () {
        return this.precio;
    }
    public int getStock () {
        return this.stock;
    }
    
    
    // toString
    
    
    @Override
    public String toString () {
        return "Nombre: "+ this.nombre + "\n"
                + "Precio: "+ this.precio + "\n"
                + "Stock: "+ this.stock + "\n";
    }
    
    /*
        • Realiza un método en el que le muestre al usuario un menú para que elija que producto
        comprar y luego le pregunte cuantas unidades desea de él. Luego se le preguntará si desea
        comprar otro producto o salir. Por último se le mostrará el importe total de la compra.
    
    */
}
