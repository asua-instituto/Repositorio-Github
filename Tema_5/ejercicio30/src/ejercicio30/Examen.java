/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author espmi
 */
public class Examen {

    private String asignatura;
    private String aula;
    private Fecha fecha;
    private Hora hora;

    public Examen() {
        this.asignatura = "";
        this.aula = "";
        this.fecha = new Fecha();
        this.hora = new Hora();
    }

    public Examen(String as, String au, Fecha fe, Hora ho) {
        this.asignatura = as;
        this.aula = au;
        this.fecha = fe;
        this.hora = ho;
    }

    public String getAsignatura() {
        return this.asignatura;
    }

    public void setAsignatura(String as) {
        this.asignatura = as;
    }

    public String getAula() {
        return this.aula;
    }

    public void setAula(String au) {
        this.aula = au;
    }

    public Fecha getFecha() {
        return this.fecha;
    }

    public void setFecha(Fecha fe) {
        this.fecha = fe;
    }

    public Hora getHora() {
        return this.hora;
    }

    public void setHora(Hora ho) {
        this.hora = ho;
    }

    @Override
    public String toString() {
        return "Asignatura: " + this.asignatura
                + " | Aula: " + this.aula
                + " | Fecha: " + this.fecha.toString()
                + " | Hora: " + this.hora.toString();
    }
}