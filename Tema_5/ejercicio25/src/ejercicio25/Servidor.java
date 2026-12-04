/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio25;

/**
 *
 * @author espmi
 */
public class Servidor extends Ordenador {

    private double tamanoMonitor;
    private String modeloTeclado;
    private String modeloRaton;

    public Servidor() {
        super();
        this.tamanoMonitor = 0.0;
        this.modeloTeclado = "";
        this.modeloRaton = "";
    }

    public Servidor(int mr, int cd, String mp, String mg, double pr, double tm, String mt, String mro) {
        super(mr, cd, mp, mg, pr);
        this.tamanoMonitor = tm;
        this.modeloTeclado = mt;
        this.modeloRaton = mro;
    }

    public double getTamanoMonitor() {
        return tamanoMonitor;
    }

    public void setTamanoMonitor(double tm) {
        this.tamanoMonitor = tm;
    }

    public String getModeloTeclado() {
        return this.modeloTeclado;
    }

    public void setModeloTeclado(String mt) {
        this.modeloTeclado = mt;
    }

    public String getModeloRaton() {
        return this.modeloRaton;
    }

    public void setModeloRaton(String mro) {
        this.modeloRaton = mro;
    }

    @Override
    public String toString() {
        return "[SERVIDOR] " + super.toString()
                + " | Monitor: " + tamanoMonitor
                + " | Teclado: " + modeloTeclado
                + " | Ratón: " + modeloRaton;
    }
}
