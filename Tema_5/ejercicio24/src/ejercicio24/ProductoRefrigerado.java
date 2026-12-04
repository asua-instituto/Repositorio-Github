/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio24;

/**
 *
 * @author espmi
 */
public class ProductoRefrigerado extends Producto{
    // Atributos
    private String codigoOrganismo;
    private String supervisionAlimentaria;
    
    // Constructor por defecto
    public ProductoRefrigerado () {
        super();
        this.codigoOrganismo = "COD-0000";
        this.supervisionAlimentaria= "En-revisión";
    }
    // Constructor parametrizado
    public ProductoRefrigerado (String fc, String nl, String cod, String sa) {
        super(fc, nl);
        this.codigoOrganismo = cod;
        this.supervisionAlimentaria = sa;
    }
    
    // getter y setter
    
    public void setCodigoOrganismo (String cod) {
        this.codigoOrganismo = cod;
    }
    public void setSupervisionAlimentaria (String sa) {
        this.supervisionAlimentaria = sa;
    }
    
    public String getCodigoOrganismo () {
        return this.codigoOrganismo;
    }
    public String getSupervisionAlimentaria () {
        return this.supervisionAlimentaria;
    }
    
    // toString
    public String toString () {
        return super.toString() 
                + "\nCódigo de Organismo: " + this.codigoOrganismo
                + "\nSupervición alimentaria: " + this.supervisionAlimentaria;
    }
}
