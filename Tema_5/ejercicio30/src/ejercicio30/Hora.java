/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio30;

/**
 *
 * @author espmi
 */
public class Hora {

    private int hora;
    private int minuto;

    public Hora() {
        this.hora = 0;
        this.minuto = 0;
    }

    public Hora(int h, int m) {
        this.hora = h;
        this.minuto = m;
    }

    public int getHora() {
        return this.hora;
    }

    public void setHora(int h) {
        this.hora = h;
    }

    public int getMinuto() {
        return this.minuto;
    }

    public void setMinuto(int m) {
        this.minuto = m;
    }

    @Override
    public String toString() {
        String textoHora = "" + this.hora;
        String textoMinuto = "" + this.minuto;

        if (this.hora < 10) {
            textoHora = "0" + this.hora;
        }
        if (this.minuto < 10) {
            textoMinuto = "0" + this.minuto;
        }

        return textoHora + ":" + textoMinuto;
    }
}
