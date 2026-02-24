package app;

import model.ProductoFinanciero;
import model.CuentaBancaria;
import model.CuentaAhorro;

/**
 * ============================================================
 * CLASE PRINCIPAL: Main
 * ============================================================
 *
 * Mini-proyecto didáctico sobre:
 * - Herencia y Object
 * - Override (@Override)
 * - toString()
 * - equals() vs ==
 * - hashCode()
 *
 * Cada sección está separada en BLOQUES DIDÁCTICOS.
 * Lee los comentarios con atención antes de ejecutar.
 *
 * Cadena de herencia del proyecto:
 * Object ← ProductoFinanciero ← CuentaBancaria ← CuentaAhorro
 * ============================================================
 */
public class Main {

    public static void main(String[] args) {

        // ===============================================================
        // BLOQUE 1 – TODAS LAS CLASES HEREDAN DE OBJECT
        // ===============================================================
        //
        // En Java, TODAS las clases heredan de java.lang.Object,
        // aunque no lo escribamos explícitamente.
        //
        // Object es la "abuela" de todas las clases.
        // Gracias a esto, cualquier objeto tiene métodos como:
        // toString(), equals(), hashCode(), getClass()...
        //
        // Vamos a comprobarlo con getClass() y getSuperclass().
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 1 – TODAS LAS CLASES HEREDAN DE OBJECT ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // Creamos un objeto de cada tipo
        ProductoFinanciero producto = new ProductoFinanciero("Producto Genérico", 0.5);
        CuentaBancaria cuenta = new CuentaBancaria("ES001", "Cuenta Nómina", 0.1, 1500.0);
        CuentaAhorro ahorro = new CuentaAhorro("ES002", "Cuenta Ahorro Joven", 1.5, 3000.0, 500.0);

        // --- ProductoFinanciero ---
        System.out.println("► Objeto: producto (ProductoFinanciero)");
        System.out.println("  getClass()                = " + producto.getClass());
        System.out.println("  getClass().getSuperclass() = " + producto.getClass().getSuperclass());
        // Resultado esperado:
        // getClass() = class model.ProductoFinanciero
        // getClass().getSuperclass() = class java.lang.Object
        // → ProductoFinanciero hereda DIRECTAMENTE de Object
        System.out.println();

        // --- CuentaBancaria ---
        System.out.println("► Objeto: cuenta (CuentaBancaria)");
        System.out.println("  getClass()                = " + cuenta.getClass());
        System.out.println("  getClass().getSuperclass() = " + cuenta.getClass().getSuperclass());
        // Resultado esperado:
        // getClass() = class model.CuentaBancaria
        // getClass().getSuperclass() = class model.ProductoFinanciero
        // → CuentaBancaria hereda de ProductoFinanciero
        System.out.println();

        // --- CuentaAhorro ---
        System.out.println("► Objeto: ahorro (CuentaAhorro)");
        System.out.println("  getClass()                = " + ahorro.getClass());
        System.out.println("  getClass().getSuperclass() = " + ahorro.getClass().getSuperclass());
        // Resultado esperado:
        // getClass() = class model.CuentaAhorro
        // getClass().getSuperclass() = class model.CuentaBancaria
        // → CuentaAhorro hereda de CuentaBancaria
        System.out.println();

        // ¿Y quién es el "abuelo" de CuentaAhorro?
        System.out.println("► Cadena completa de herencia de CuentaAhorro:");
        Class<?> clase = ahorro.getClass();
        while (clase != null) {
            System.out.println("  → " + clase.getName());
            clase = clase.getSuperclass();
        }
        // Resultado esperado:
        // → model.CuentaAhorro
        // → model.CuentaBancaria
        // → model.ProductoFinanciero
        // → java.lang.Object
        // (Object no tiene padre, así que termina ahí)
        System.out.println();

        // ===============================================================
        // BLOQUE 2 – OVERRIDE BÁSICO (mostrarTipo)
        // ===============================================================
        //
        // El método mostrarTipo() está definido en ProductoFinanciero
        // y es SOBRESCRITO en CuentaBancaria y CuentaAhorro.
        //
        // Cuando llamamos a mostrarTipo() sobre un objeto, Java
        // ejecuta la versión del método que pertenece al TIPO REAL
        // del objeto (no al tipo de la variable).
        //
        // Esto es lo que significa "sobrescribir" (override):
        // → La subclase REEMPLAZA el comportamiento del método heredado.
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 2 – OVERRIDE BÁSICO (mostrarTipo)      ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("► Llamamos a mostrarTipo() en cada objeto:");
        System.out.println();

        System.out.print("  producto.mostrarTipo() → ");
        producto.mostrarTipo();
        // Ejecuta la versión de ProductoFinanciero

        System.out.print("  cuenta.mostrarTipo()   → ");
        cuenta.mostrarTipo();
        // Ejecuta la versión de CuentaBancaria (sobrescrita)

        System.out.print("  ahorro.mostrarTipo()   → ");
        ahorro.mostrarTipo();
        // Ejecuta la versión de CuentaAhorro (sobrescrita)

        System.out.println();
        System.out.println("  ℹ️  Cada clase tiene su propia versión de mostrarTipo().");
        System.out.println("     El método de la subclase SUSTITUYE al de la clase padre.");
        System.out.println();

        // ===============================================================
        // BLOQUE 3 – @Override COMO "AIRBAG" DEL COMPILADOR
        // ===============================================================
        //
        // La anotación @Override NO es obligatoria para sobrescribir,
        // pero es MUY RECOMENDABLE porque:
        //
        // 1. Si te equivocas en el nombre del método,
        // el compilador te avisa con un ERROR.
        //
        // 2. Si cambias los parámetros sin querer,
        // el compilador te avisa con un ERROR.
        //
        // 3. Si escribes mal la anotación (@Overrid),
        // el compilador te avisa con un ERROR.
        //
        // Sin @Override, los errores de nombre son INVISIBLES:
        // Java crea un método NUEVO en vez de sobrescribir,
        // y el programa compila pero no hace lo esperado.
        //
        // ¡Es como un airbag: no evita el accidente,
        // pero te protege cuando ocurre!
        //
        // Los ejemplos de errores están en CuentaBancaria.java
        // como código comentado. ¡Descoméntalos para probar!
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 3 – @Override COMO 'AIRBAG'            ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Este bloque es TEÓRICO. Los ejemplos de errores están");
        System.out.println("  en CuentaBancaria.java como código COMENTADO.");
        System.out.println();
        System.out.println("  Prueba a descomentar cada caso para ver qué ocurre:");
        System.out.println();
        System.out.println("  CASO A → mostrarTipos() SIN @Override");
        System.out.println("           ⚠️  Compila, pero NO sobrescribe (¡BUG silencioso!)");
        System.out.println();
        System.out.println("  CASO B → mostrarTipos() CON @Override");
        System.out.println("           ❌ NO compila: el compilador detecta el error");
        System.out.println();
        System.out.println("  CASO C → @Overrid (mal escrito)");
        System.out.println("           ❌ NO compila: anotación no reconocida");
        System.out.println();
        System.out.println("  CASO D → mostrarTipo(String texto) con @Override");
        System.out.println("           ❌ NO compila: la firma no coincide con la del padre");
        System.out.println();

        // ===============================================================
        // BLOQUE 4 – toString()
        // ===============================================================
        //
        // Cuando hacemos System.out.println(objeto), Java llama
        // internamente a objeto.toString().
        //
        // Si NO sobrescribimos toString():
        // → Se usa la versión de Object, que devuelve algo como:
        // "model.ProductoFinanciero@6d06d69c"
        // (nombre de la clase + @ + hashCode en hexadecimal)
        // ¡No es nada útil!
        //
        // Si SÍ sobrescribimos toString():
        // → Podemos devolver un texto legible con los datos del objeto.
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 4 – toString()                         ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // --- SIN override de toString() ---
        // ProductoFinanciero NO tiene toString() sobrescrito,
        // así que usa el de Object.
        System.out.println("► SIN override de toString() (ProductoFinanciero):");
        System.out.println("  System.out.println(producto) → " + producto);
        // Resultado esperado: algo como "model.ProductoFinanciero@1a2b3c4d"
        // ¡Eso no nos dice nada útil!
        System.out.println();

        // --- CON override de toString() ---
        // CuentaBancaria SÍ tiene toString() sobrescrito.
        System.out.println("► CON override de toString() (CuentaBancaria):");
        System.out.println("  System.out.println(cuenta)   → " + cuenta);
        // Resultado esperado: "CuentaBancaria{id='ES001', nombre='Cuenta Nómina', ...}"
        // ¡Ahora sí vemos datos útiles!
        System.out.println();

        // --- CON override usando super.toString() ---
        // CuentaAhorro sobrescribe toString() y REUTILIZA el de CuentaBancaria
        // con super.toString(), añadiendo su información propia.
        System.out.println("► CON override + super.toString() (CuentaAhorro):");
        System.out.println("  System.out.println(ahorro)   → " + ahorro);
        // Resultado esperado: "CuentaBancaria{...} + CuentaAhorro{limiteRetiro=500.0€}"
        // Combina la info del padre con la suya propia.
        System.out.println();

        System.out.println("  ℹ️  Recuerda: println(objeto) llama a objeto.toString()");
        System.out.println("     internamente. ¡Sobrescribir toString() es MUY útil!");
        System.out.println();

        // ===============================================================
        // BLOQUE 5 – equals() VS ==
        // ===============================================================
        //
        // == compara REFERENCIAS (direcciones de memoria).
        // → ¿Son exactamente el MISMO objeto en memoria?
        //
        // equals() en Object también compara REFERENCIAS (por defecto).
        // → Pero podemos SOBRESCRIBIRLO para comparar por CONTENIDO.
        //
        // En CuentaBancaria hemos sobrescrito equals() para que
        // dos cuentas sean "iguales" si tienen el MISMO id.
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 5 – equals() VS ==                     ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        // Creamos dos objetos con los MISMOS datos
        CuentaBancaria cuenta1 = new CuentaBancaria("ES100", "Mi Cuenta", 0.5, 2000.0);
        CuentaBancaria cuenta2 = new CuentaBancaria("ES100", "Mi Cuenta", 0.5, 2000.0);

        // Un tercer objeto que es el MISMO que cuenta1 (misma referencia)
        CuentaBancaria cuenta3 = cuenta1;

        System.out.println("  Hemos creado:");
        System.out.println("    cuenta1 = new CuentaBancaria(\"ES100\", \"Mi Cuenta\", 0.5, 2000.0)");
        System.out.println("    cuenta2 = new CuentaBancaria(\"ES100\", \"Mi Cuenta\", 0.5, 2000.0)");
        System.out.println("    cuenta3 = cuenta1  (apunta al MISMO objeto)");
        System.out.println();

        // --- Comparación con == ---
        System.out.println("► Comparación con == (compara REFERENCIAS / direcciones de memoria):");
        System.out.println();

        System.out.println("  cuenta1 == cuenta2  → " + (cuenta1 == cuenta2));
        // false → Son dos objetos DIFERENTES en memoria, aunque tengan los mismos
        // datos.
        System.out.println("    ↳ false: son objetos DISTINTOS en memoria (dos 'new' diferentes)");
        System.out.println();

        System.out.println("  cuenta1 == cuenta3  → " + (cuenta1 == cuenta3));
        // true → cuenta3 apunta al MISMO objeto que cuenta1.
        System.out.println("    ↳ true: cuenta3 apunta al MISMO objeto que cuenta1");
        System.out.println();

        // --- Comparación con equals() ---
        System.out.println("► Comparación con equals() (compara CONTENIDO, gracias al override):");
        System.out.println();

        System.out.println("  cuenta1.equals(cuenta2)  → " + cuenta1.equals(cuenta2));
        // true → Nuestro equals() compara por 'id', y ambos tienen id="ES100"
        System.out.println("    ↳ true: ambas tienen id=\"ES100\" (mismo contenido)");
        System.out.println();

        System.out.println("  cuenta1.equals(cuenta3)  → " + cuenta1.equals(cuenta3));
        // true → Son el mismo objeto, así que obviamente son iguales.
        System.out.println("    ↳ true: son el mismo objeto");
        System.out.println();

        // --- Comparación con un objeto de id diferente ---
        CuentaBancaria cuentaDiferente = new CuentaBancaria("ES999", "Otra Cuenta", 2.0, 500.0);

        System.out.println("  cuentaDiferente tiene id=\"ES999\"");
        System.out.println("  cuenta1.equals(cuentaDiferente)  → " + cuenta1.equals(cuentaDiferente));
        // false → Tienen ids diferentes
        System.out.println("    ↳ false: ids diferentes (\"ES100\" vs \"ES999\")");
        System.out.println();

        // --- Comparación con null ---
        System.out.println("  cuenta1.equals(null)  → " + cuenta1.equals(null));
        // false → Nuestro equals() comprueba null y devuelve false.
        System.out.println("    ↳ false: comparar con null siempre es false");
        System.out.println();

        System.out.println("  ℹ️  RESUMEN:");
        System.out.println("     ==       compara REFERENCIAS (¿es el mismo objeto en memoria?)");
        System.out.println("     equals() compara CONTENIDO   (¿tienen los mismos datos?)");
        System.out.println("              (solo si lo hemos sobrescrito; si no, hace lo mismo que ==)");
        System.out.println();

        // ===============================================================
        // BLOQUE 6 – hashCode()
        // ===============================================================
        //
        // REGLA DE ORO:
        // "Si dos objetos son iguales según equals(),
        // DEBEN devolver el MISMO hashCode()."
        //
        // Si redefinimos equals() pero NO redefinimos hashCode(),
        // podríamos tener problemas con HashMap, HashSet, etc.
        //
        // En este ejemplo simplemente verificamos que dos objetos
        // "iguales" devuelven el mismo hashCode().
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   BLOQUE 6 – hashCode()                         ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();

        System.out.println("  REGLA DE ORO:");
        System.out.println("  \"Si equals() devuelve true → hashCode() DEBE ser igual.\"");
        System.out.println();

        System.out.println("► cuenta1 y cuenta2 son equals() → true");
        System.out.println("  cuenta1.hashCode() = " + cuenta1.hashCode());
        System.out.println("  cuenta2.hashCode() = " + cuenta2.hashCode());
        System.out.println("  ¿Son iguales?      = " + (cuenta1.hashCode() == cuenta2.hashCode()));
        // true → Mismo id → mismo hashCode
        System.out.println("    ↳ ✅ Correcto: mismos datos → mismo hashCode");
        System.out.println();

        System.out.println("► cuenta1 y cuentaDiferente NO son equals()");
        System.out.println("  cuenta1.hashCode()         = " + cuenta1.hashCode());
        System.out.println("  cuentaDiferente.hashCode() = " + cuentaDiferente.hashCode());
        System.out.println("  ¿Son iguales?              = " + (cuenta1.hashCode() == cuentaDiferente.hashCode()));
        // false (muy probablemente) → Ids distintos → hashCodes distintos
        System.out.println("    ↳ Diferentes datos → normalmente diferente hashCode");
        System.out.println("      (aunque NO es obligatorio que sean diferentes)");
        System.out.println();

        System.out.println("  ℹ️  Nuestro hashCode() se basa en 'id', igual que equals().");
        System.out.println("     Así cumplimos la regla de oro.");
        System.out.println();

        // ===============================================================
        // RETOS PARA EL ALUMNADO
        // ===============================================================

        System.out.println("╔══════════════════════════════════════════════════╗");
        System.out.println("║   🎯 RETOS PARA EL ALUMNADO                     ║");
        System.out.println("╚══════════════════════════════════════════════════╝");
        System.out.println();
        System.out.println("  Prueba a hacer estos cambios y observa qué ocurre:");
        System.out.println();
        System.out.println("  1. ¿Qué ocurre si QUITAS @Override de mostrarTipo()");
        System.out.println("     en CuentaBancaria y escribes mal el nombre?");
        System.out.println("     → Pista: el programa compilará, pero no hará lo esperado.");
        System.out.println();
        System.out.println("  2. ¿Qué ocurre si en equals() ELIMINAS la comprobación");
        System.out.println("     con instanceof?");
        System.out.println("     → Prueba a comparar una CuentaBancaria con un String.");
        System.out.println("     → Pista: podría lanzar ClassCastException.");
        System.out.println();
        System.out.println("  3. ¿Qué pasa si redefinimos equals() pero BORRAMOS");
        System.out.println("     el override de hashCode()?");
        System.out.println("     → Prueba a meter cuenta1 y cuenta2 en un HashSet.");
        System.out.println("     → Pista: el HashSet podría guardar ambas aunque sean 'iguales'.");
        System.out.println();
        System.out.println("  4. Crea una nueva clase 'DepositoPlazoFijo' que herede de");
        System.out.println("     ProductoFinanciero. Sobrescribe toString() y mostrarTipo().");
        System.out.println();
        System.out.println("  5. ¿Qué muestra getClass().getSuperclass() para un objeto");
        System.out.println("     de tipo Object? → Pista: null (Object no tiene padre).");
        System.out.println();
        System.out.println("  6. Sobrescribe equals() en CuentaAhorro para que dos cuentas");
        System.out.println("     de ahorro sean iguales solo si tienen el mismo id Y el");
        System.out.println("     mismo límite de retiro.");
        System.out.println();
        System.out.println("══════════════════════════════════════════════════════");
        System.out.println("  ¡Fin del programa! Revisa los comentarios en el código");
        System.out.println("  para entender cada detalle.");
        System.out.println("══════════════════════════════════════════════════════");
    }
}
