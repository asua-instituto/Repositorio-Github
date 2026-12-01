package ejercicio20;

public class Cuenta {

    // Atributos
    private float saldo;
    private int ingresos;
    private int retiradas;
    private int opeValidas;
    private int entErroneas;

    // Constructor por defecto (Opción 1: cuenta vacía)
    public Cuenta() {
        this.saldo = 0.0f;
        this.ingresos = 0;
        this.retiradas = 0;
        this.opeValidas = 0;
        this.entErroneas = 0;
    }

    // Constructor con saldo inicial (Opción 2)
    public Cuenta(float saldoInicial) {
        this.saldo = saldoInicial;
        this.ingresos = 0;
        this.retiradas = 0;
        this.opeValidas = 0;
        this.entErroneas = 0;
    }

    // Constructor parametrizado completo
    public Cuenta(float sa, int in, int re, int op, int err) {
        this.saldo = sa;
        this.ingresos = in;
        this.retiradas = re;
        this.opeValidas = op;
        this.entErroneas = err;
    }

    // Setters
    public void setSaldo(float sa) {
        this.saldo = sa;
    }

    public void setIngresos(int in) {
        this.ingresos = in;
    }

    public void setRetiradas(int re) {
        this.retiradas = re;
    }

    public void setOpeValidas(int op) {
        this.opeValidas = op;
    }

    public void setEntErroneas(int en) {
        this.entErroneas = en;
    }

    // Getters
    public int getIngresos() {
        return this.ingresos;
    }

    public int getRetiradas() {
        return this.retiradas;
    }

    public int getOpeValidas() {
        return this.opeValidas;
    }

    public int getEntErroneas() {
        return this.entErroneas;
    }

    // Métodos pedidos en el enunciado
    public void ingresar(float c) {
        this.saldo += c;
        this.ingresos++;
        this.opeValidas++;
    }

    public void extraer(float c) {
        this.saldo -= c;
        this.retiradas++;
        this.opeValidas++;
    }

    public float getSaldo() {
        return this.saldo;
    }

    @Override
    public String toString() {
        return "Saldo actual: " + this.saldo + " €\n"
                + "Número de ingresos: " + this.ingresos + "\n"
                + "Número de retiradas: " + this.retiradas + "\n"
                + "Operaciones válidas: " + this.opeValidas + "\n"
                + "Entradas erróneas: " + this.entErroneas;
    }
}