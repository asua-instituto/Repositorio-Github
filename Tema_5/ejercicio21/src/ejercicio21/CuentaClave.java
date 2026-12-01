package ejercicio21;

public class CuentaClave extends Cuenta {

    // Nuevo atributo propio de CuentaClave
    private String clave;

    // Constructor por defecto
    public CuentaClave() {
        super(); // Llama al constructor Cuenta() del padre
        this.clave = "";
    }

    // Constructor para la Opción 1 (cuenta vacía + clave)
    public CuentaClave(String clave) {
        super(); // Inicializa saldo a 0.0 y contadores a 0
        this.clave = clave;
    }

    // Constructor para la Opción 2 (saldo inicial + clave)
    public CuentaClave(float saldoInicial, String clave) {
        super(saldoInicial); // Llama a Cuenta(float saldoInicial)
        this.clave = clave;
    }

    // Getter y Setter de clave
    public String getClave() {
        return this.clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    /**
     * Sobrescribe extraer(): solo saca dinero si hay saldo suficiente.
     * Si no hay suficiente, no hace nada ni muestra avisos.
     */
    public void extraer(float c) {
        if (this.getSaldo() >= c) {
            super.extraer(c); // Ejecuta el extraer() original de Cuenta
        }
    }

    @Override
    public String toString() {
        return super.toString() + "\nClave asociada: " + this.clave;
    }
}