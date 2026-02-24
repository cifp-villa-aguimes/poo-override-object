package model;

/**
 * ============================================================
 * CLASE: CuentaAhorro (hereda de CuentaBancaria)
 * ============================================================
 *
 * Cadena de herencia COMPLETA:
 * Object ← ProductoFinanciero ← CuentaBancaria ← CuentaAhorro
 *
 * Esta es la clase más "hija" de la jerarquía.
 * Hereda TODO lo de CuentaBancaria, que a su vez hereda
 * de ProductoFinanciero, que a su vez hereda de Object.
 *
 * En esta clase veremos:
 * - Override de mostrarTipo() → BLOQUE 2
 * - Override de toString() usando super → BLOQUE 4
 * ============================================================
 */
public class CuentaAhorro extends CuentaBancaria {

    // -------------------------------------------------------
    // ATRIBUTO PROPIO
    // -------------------------------------------------------
    private double limiteRetiro; // Límite máximo de retiro diario

    // -------------------------------------------------------
    // CONSTRUCTOR
    // Usamos super() para llamar al constructor de CuentaBancaria.
    // -------------------------------------------------------
    public CuentaAhorro(String id, String nombre, double interes, double saldo, double limiteRetiro) {
        super(id, nombre, interes, saldo); // Llama al constructor de CuentaBancaria
        this.limiteRetiro = limiteRetiro;
    }

    // ===============================================================
    // BLOQUE 2 – OVERRIDE DE mostrarTipo()
    // ===============================================================
    //
    // Sobrescribimos el método que ya fue sobrescrito en CuentaBancaria.
    // Java siempre ejecuta la versión MÁS ESPECÍFICA del método,
    // es decir, la del tipo real del objeto.
    //
    // Si creamos un objeto CuentaAhorro y llamamos a mostrarTipo(),
    // se ejecutará ESTA versión, no la de CuentaBancaria ni la de
    // ProductoFinanciero.
    // ===============================================================
    @Override
    public void mostrarTipo() {
        System.out.println("[CuentaAhorro] Soy una cuenta de ahorro con límite de retiro.");
    }

    // ===============================================================
    // BLOQUE 4 – OVERRIDE DE toString() USANDO super.toString()
    // ===============================================================
    //
    // Aquí reutilizamos el toString() de CuentaBancaria (la clase
    // padre) con super.toString() y le AÑADIMOS información propia.
    //
    // Esto es una buena práctica: no repetir código y aprovechar
    // lo que ya hace la clase padre.
    // ===============================================================
    @Override
    public String toString() {
        // Llamamos al toString() de CuentaBancaria y añadimos nuestro atributo
        return super.toString()
                + " + CuentaAhorro{"
                + "limiteRetiro=" + limiteRetiro + "€"
                + '}';
    }

    // -------------------------------------------------------
    // GETTER
    // -------------------------------------------------------
    public double getLimiteRetiro() {
        return limiteRetiro;
    }
}
