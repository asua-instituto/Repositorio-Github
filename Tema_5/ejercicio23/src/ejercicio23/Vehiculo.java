/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio23;

/**
 *
 * @author espmi
 */
public class Vehiculo {

    // Atributos
    private String matricula;
    private String modelo;
    private float potenciaCV;

    // Constructor por defecto:
    public Vehiculo() {
        this.matricula = "";
        this.modelo = "";
        this.potenciaCV = 0.0f;
    }

    // Constructor parametrizado:
    public Vehiculo(String ma, String mo, float po) {
        this.matricula = ma;
        this.modelo = mo;
        this.potenciaCV = po;
    }

    // Getter y Setter:
    public void setMatricula(String ma) {
        this.matricula = ma;
    }

    public void setModelo(String mo) {
        this.modelo = mo;
    }

    public void setPotenciaCV(float po) {
        this.potenciaCV = po;
    }

    public String getMatricula() {
        return this.matricula;
    }

    public String getModelo() {
        return this.modelo;
    }

    public float getpotenciaCV() {
        return this.potenciaCV;
    }

    // toString
    public String toString() {
        return "Matricula: " + this.matricula
                + "Modelo: " + this.modelo
                + "PotenciaCV: " + this.potenciaCV;
    }

}
