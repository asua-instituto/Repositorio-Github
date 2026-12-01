/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio22;

/**
 *
 * @author espmi
 */
public class Ejercicio22 {

    /*
        Ejercicio 22.- Desarrolle a un programa en JAVA en el que se creen 3 objetos. Cada objeto
        contiene como atributos el nombre de un producto de una tienda de mascotas, su precio y
        su stock.
    
        • Utiliza un constructor para establecer el nombre de cada producto, su precio y su stock.
        Establécelos tú al crear el objeto, no hace falta que se los pidas al usuario.
    
        • Realiza un método en el que le muestre al usuario un menú para que elija que producto
        comprar y luego le pregunte cuantas unidades desea de él. Luego se le preguntará si desea
        comprar otro producto o salir. Por último se le mostrará el importe total de la compra.
    
        • Actualiza el valor del stock de un producto cuando el usuario lo compre. En caso de que el
        usuario pida más unidades de las que quedan se le avisará por pantalla del error, se le
        comunicarán las unidades restantes y le volverá a mostrar el menú para que elija un
        producto. Para ello, necesitarás un método para comprobar el stock, que devolverá true o
        false en función de si hay o no hay stock suficiente.
    */
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Tienda mascota1 = new Tienda("Pienso", 10, 7);
        Tienda mascota2 = new Tienda("Corta uñas", 15, 5);
        Tienda mascota3 = new Tienda("Cuna", 20, 3);
        
        Operaciones.ejecutarOpciones(mascota1, mascota2, mascota3);
        
    }
    
}
