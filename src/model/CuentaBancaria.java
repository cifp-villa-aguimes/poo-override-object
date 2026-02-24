package model;

import java.util.Objects;

/**
 * ============================================================
 * CLASE: CuentaBancaria (hereda de ProductoFinanciero)
 * ============================================================
 *
 * Cadena de herencia:
 * Object ← ProductoFinanciero ← CuentaBancaria
 *
 * En esta clase veremos:
 * - Override de mostrarTipo() → BLOQUE 2
 * - Override de toString() → BLOQUE 4
 * - Override de equals() → BLOQUE 5
 * - Override de hashCode() → BLOQUE 6
 * ============================================================
 */
public class CuentaBancaria extends ProductoFinanciero {

    // -------------------------------------------------------
    // ATRIBUTOS PROPIOS
    // -------------------------------------------------------
    protected String id; // Identificador único de la cuenta
    protected double saldo; // Saldo actual en euros

    // -------------------------------------------------------
    // CONSTRUCTOR
    // Usamos super() para llamar al constructor de la clase
    // padre (ProductoFinanciero).
    // -------------------------------------------------------
    public CuentaBancaria(String id, String nombre, double interes, double saldo) {
        super(nombre, interes); // Llama al constructor de ProductoFinanciero
        this.id = id;
        this.saldo = saldo;
    }

    // ===============================================================
    // BLOQUE 2 – OVERRIDE DE mostrarTipo()
    // ===============================================================
    //
    // Al usar @Override, le decimos al compilador:
    // "Estoy sobrescribiendo un método que existe en la clase padre."
    //
    // Si nos equivocamos en el nombre o en los parámetros,
    // el compilador nos avisará con un ERROR.
    //
    // SIN @Override, un error de nombre crearía un método NUEVO
    // y el programa compilaría... ¡pero no haría lo que esperamos!
    // ===============================================================
    @Override
    public void mostrarTipo() {
        System.out.println("[CuentaBancaria] Soy una cuenta bancaria estándar.");
    }

    // ===============================================================
    // BLOQUE 3 – EJEMPLOS DE ERRORES CON @Override (COMENTADOS)
    // ===============================================================

    // ----- CASO A: Sin @Override y nombre incorrecto -----
    // Este método compila SIN error, pero NO sobrescribe mostrarTipo()
    // porque el nombre es diferente (lleva una "s" de más).
    // Java lo trata como un método NUEVO.
    // ¡Este es un BUG silencioso muy difícil de detectar!
    //
    // public void mostrarTipos() {
    // System.out.println("Esto NO sobrescribe nada, es un método nuevo.");
    // }

    // ----- CASO B: Con @Override y nombre incorrecto -----
    // Si descomentamos esto, el compilador dará ERROR:
    // "Method does not override or implement a method from a supertype"
    // Esto es porque @Override actúa como "airbag" y nos avisa.
    //
    // @Override
    // public void mostrarTipos() {
    // System.out.println("Esto NO compila gracias a @Override.");
    // }

    // ----- CASO C: Anotación mal escrita (@Overrid) -----
    // Si descomentamos esto, el compilador dará ERROR:
    // "Overrid cannot be resolved to a type"
    // Java no reconoce la anotación y no compila.
    //
    // @Overrid
    // public void mostrarTipo() {
    // System.out.println("Esto NO compila, la anotación está mal.");
    // }

    // ----- CASO D: Con @Override pero cambiando la firma (parámetros) -----
    // Si descomentamos esto, el compilador dará ERROR:
    // "Method does not override or implement a method from a supertype"
    // Añadir un parámetro cambia la FIRMA del método.
    // Java lo trata como un método DIFERENTE (sobrecarga, no override).
    //
    // @Override
    // public void mostrarTipo(String texto) {
    // System.out.println("Esto NO compila: la firma no coincide.");
    // }

    // ===============================================================
    // BLOQUE 4 – OVERRIDE DE toString()
    // ===============================================================
    //
    // ¿Qué hace toString()?
    // - Es un método heredado de Object.
    // - Por defecto devuelve algo como: "model.CuentaBancaria@1a2b3c"
    // (nombre de la clase + @ + código hash en hexadecimal).
    // - Cuando hacemos System.out.println(objeto), Java llama
    // internamente a objeto.toString().
    //
    // Al sobrescribirlo, conseguimos que se muestre información
    // útil y legible del objeto.
    // ===============================================================
    @Override
    public String toString() {
        return "CuentaBancaria{"
                + "id='" + id + '\''
                + ", nombre='" + nombre + '\''
                + ", interes=" + interes + "%"
                + ", saldo=" + saldo + "€"
                + '}';
    }

    // ===============================================================
    // BLOQUE 5 – OVERRIDE DE equals()
    // ===============================================================
    //
    // ¿Para qué sirve equals()?
    // - En Object, equals() compara REFERENCIAS (igual que ==).
    // Es decir, solo devuelve true si son EXACTAMENTE el mismo
    // objeto en memoria.
    // - Al sobrescribirlo, podemos definir CUÁNDO dos objetos
    // son "iguales" según nuestro criterio (p.ej., mismo id).
    //
    // Pasos típicos dentro de equals():
    // 1. Comprobar si es el mismo objeto (this == obj) → true.
    // 2. Comprobar si el otro es null → false.
    // 3. Comprobar si son de la misma clase con instanceof.
    // 4. Hacer casting y comparar los atributos relevantes.
    // ===============================================================
    @Override
    public boolean equals(Object obj) {

        // Paso 1: ¿Es exactamente el mismo objeto en memoria?
        if (this == obj) {
            return true;
        }

        // Paso 2: ¿El otro objeto es null?
        if (obj == null) {
            return false;
        }

        // Paso 3: ¿Es una instancia de CuentaBancaria (o subclase)?
        // instanceof devuelve false si obj es null, así que el paso 2
        // es opcional, pero lo dejamos por claridad didáctica.
        if (!(obj instanceof CuentaBancaria)) {
            return false;
        }

        // Paso 4: Casting seguro (ya sabemos que es CuentaBancaria)
        CuentaBancaria otra = (CuentaBancaria) obj;

        // Paso 5: Comparamos por el atributo 'id'
        // Usamos Objects.equals() para evitar NullPointerException
        // si alguno de los id fuera null.
        return Objects.equals(this.id, otra.id);
    }

    // ===============================================================
    // BLOQUE 6 – OVERRIDE DE hashCode()
    // ===============================================================
    //
    // REGLA DE ORO:
    // "Si dos objetos son iguales según equals(),
    // entonces DEBEN devolver el MISMO hashCode()."
    //
    // ¿Por qué?
    // - Algunas estructuras de datos (HashMap, HashSet...) usan
    // hashCode() para organizar los objetos internamente.
    // - Si equals() dice que dos objetos son iguales pero tienen
    // distinto hashCode(), esas estructuras fallarán.
    //
    // Como nuestro equals() compara por 'id', nuestro hashCode()
    // también debe basarse en 'id'.
    // ===============================================================
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // -------------------------------------------------------
    // GETTERS
    // -------------------------------------------------------
    public String getId() {
        return id;
    }

    public double getSaldo() {
        return saldo;
    }
}
