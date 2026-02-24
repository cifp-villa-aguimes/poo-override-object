package model;

/**
 * ============================================================
 * CLASE BASE: ProductoFinanciero
 * ============================================================
 *
 * Esta clase es la RAÍZ de nuestra jerarquía de herencia.
 *
 * Cadena de herencia:
 * Object ← ProductoFinanciero ← CuentaBancaria ← CuentaAhorro
 *
 * IMPORTANTE:
 * Aunque NO escribamos "extends Object", Java lo hace
 * automáticamente. Todas las clases en Java heredan de Object.
 *
 * Esto significa que ProductoFinanciero ya tiene métodos como:
 * - toString()
 * - equals(Object obj)
 * - hashCode()
 * - getClass()
 * ... ¡heredados de Object!
 * ============================================================
 */
public class ProductoFinanciero {

    // -------------------------------------------------------
    // ATRIBUTOS
    // -------------------------------------------------------
    protected String nombre; // Nombre del producto financiero
    protected double interes; // Tipo de interés (ej: 1.5 = 1.5%)

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------
    public ProductoFinanciero(String nombre, double interes) {
        this.nombre = nombre;
        this.interes = interes;
    }

    // -------------------------------------------------------
    // MÉTODO: mostrarTipo()
    //
    // Este método será SOBRESCRITO (override) en las subclases.
    // Cuando una subclase lo sobrescribe, el método de la
    // subclase "sustituye" a este al ser llamado sobre un
    // objeto de esa subclase.
    // -------------------------------------------------------
    public void mostrarTipo() {
        System.out.println("[ProductoFinanciero] Soy un producto financiero genérico.");
    }

    // -------------------------------------------------------
    // GETTERS (necesarios para acceder desde subclases y Main)
    // -------------------------------------------------------
    public String getNombre() {
        return nombre;
    }

    public double getInteres() {
        return interes;
    }
}
