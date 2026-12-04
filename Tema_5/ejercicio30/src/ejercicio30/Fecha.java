/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author espmi
 */
public class Fecha {

    private int dia;
    private int mes;
    private int anio;

    public Fecha() {
        this.dia = 1;
        this.mes = 1;
        this.anio = 2000;
    }

    public Fecha(int d, int m, int a) {
        this.dia = d;
        this.mes = m;
        this.anio = a;
    }

    public int getDia() {
        return this.dia;
    }

    public void setDia(int d) {
        this.dia = d;
    }

    public int getMes() {
        return this.mes;
    }

    public void setMes(int m) {
        this.mes = m;
    }

    public int getAnio() {
        return this.anio;
    }

    public void setAnio(int a) {
        this.anio = a;
    }

    @Override
    public String toString() {
        String textoDia = "" + this.dia;
        String textoMes = "" + this.mes;

        if (this.dia < 10) {
            textoDia = "0" + this.dia;
        }
        if (this.mes < 10) {
            textoMes = "0" + this.mes;
        }

        return textoDia + "/" + textoMes + "/" + this.anio;
    }
}
