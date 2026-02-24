# POO en Java: Override, Object, toString, equals y hashCode

> **Proyecto didáctico para 1.º DAM / DAW**
> Módulo: Programación · Tema: Herencia y la clase Object

---

## Qué es este proyecto

Este es un **mini-proyecto Java de ejemplo** pensado para que entiendas, paso a paso, cómo funciona la sobrescritura de métodos (`override`) y por qué la clase `Object` es tan importante en Java.

El código está **muy comentado en español** y la salida por consola te va explicando qué ocurre en cada momento. La idea es que lo ejecutes, leas la consola y luego vayas al código fuente para entender cada línea.

---

## Qué necesitas saber antes

Antes de empezar con este proyecto, deberías tener claro:

- Qué es una **clase** y un **objeto**.
- Cómo funciona la **herencia** (`extends`).
- Para qué sirven los **constructores**, `super()` y `this()`.
- Qué significa, a nivel general, **sobrescribir un método**.

Si todo esto te suena, estás listo para seguir.

---

## Qué vas a aprender

El proyecto se divide en **6 bloques** que se ejecutan uno detrás de otro. Cada bloque enseña un concepto diferente:

| Bloque | Concepto                    | En pocas palabras                                                                      |
| :----: | --------------------------- | -------------------------------------------------------------------------------------- |
|   1    | **Herencia y Object**       | Todas las clases en Java heredan de `Object`, aunque no lo escribas.                   |
|   2    | **Override básico**         | Una subclase puede _sustituir_ un método de la clase padre.                            |
|   3    | **`@Override` como airbag** | La anotación `@Override` hace que el compilador te avise si metes la pata.             |
|   4    | **`toString()`**            | Controla qué se muestra cuando haces `System.out.println(objeto)`.                     |
|   5    | **`equals()` vs `==`**      | `==` compara referencias (memoria), `equals()` compara contenido (si lo sobrescribes). |
|   6    | **`hashCode()`**            | Si redefinimos `equals()`, debemos redefinir `hashCode()` de forma coherente.          |

---

## Estructura del proyecto

```
HerenciaOverride/
├── src/
│   ├── app/
│   │   └── Main.java                  ← Programa principal (los 6 bloques + retos)
│   └── model/
│       ├── ProductoFinanciero.java     ← Clase base (hereda de Object)
│       ├── CuentaBancaria.java         ← Hereda de ProductoFinanciero
│       └── CuentaAhorro.java           ← Hereda de CuentaBancaria
├── lib/                                ← (vacío, no usamos librerías externas)
├── .gitignore
└── README.md                           ← Este archivo
```

---

## Cadena de herencia

Así es la jerarquía de clases del proyecto. Léela de derecha a izquierda:

```
Object  ←  ProductoFinanciero  ←  CuentaBancaria  ←  CuentaAhorro
```

- `CuentaAhorro` hereda de `CuentaBancaria`.
- `CuentaBancaria` hereda de `ProductoFinanciero`.
- `ProductoFinanciero` hereda de `Object` (aunque no lo escribamos).
- **`Object`** es la clase raíz de TODAS las clases en Java.

---

## Cómo ejecutar el proyecto

### Opción A – Desde VS Code (recomendada)

1. Abre la carpeta del proyecto en VS Code.
2. Asegúrate de tener instalada la extensión **Extension Pack for Java**.
3. Abre `src/app/Main.java`.
4. Pulsa el botón **Run** (▶) que aparece encima del método `main`.

### Opción B – Desde terminal

```bash
# 1. Situarse en la carpeta del proyecto
cd HerenciaOverride

# 2. Compilar (genera los .class en la carpeta bin/)
javac -d bin src/model/*.java src/app/Main.java

# 3. Ejecutar
java -cp bin app.Main
```

> **Nota:** Necesitas tener el JDK instalado (Java 17 o superior recomendado).

---

## Qué hace cada archivo

### `ProductoFinanciero.java`

- Es la **clase base** de la jerarquía.
- Tiene dos atributos: `nombre` e `interes`.
- Define el método `mostrarTipo()` que será sobrescrito por las subclases.
- **No sobrescribe** `toString()`, así que usa el de `Object` (verás algo como `model.ProductoFinanciero@1a2b3c`).

### `CuentaBancaria.java`

- Hereda de `ProductoFinanciero`.
- Añade los atributos `id` y `saldo`.
- **Sobrescribe** `mostrarTipo()`, `toString()`, `equals()` y `hashCode()`.
- Contiene **4 ejemplos de errores comentados** (Bloque 3) para que pruebes a descomentarlos y veas qué pasa.

### `CuentaAhorro.java`

- Hereda de `CuentaBancaria`.
- Añade el atributo `limiteRetiro`.
- **Sobrescribe** `mostrarTipo()` y `toString()` (este último usando `super.toString()` para reutilizar el del padre).

### `Main.java`

- Es el **programa principal** que ejecuta los 6 bloques didácticos.
- Cada bloque está claramente separado con comentarios.
- Al final incluye una sección de **retos para practicar**.

---

## Los bloques, explicados

### Bloque 1 – Herencia y Object

Usa `getClass()` y `getSuperclass()` para recorrer la cadena de herencia y demostrar que **toda clase en Java termina heredando de `Object`**.

### Bloque 2 – Override básico

Llama a `mostrarTipo()` en objetos de las 3 clases. Cada uno ejecuta **su propia versión** del método, demostrando que la subclase _sustituye_ el comportamiento del padre.

### Bloque 3 – `@Override` como airbag

No ejecuta código: explica en consola los **4 casos de error** que están comentados en `CuentaBancaria.java`. La idea es que los descomentes uno a uno para ver qué ocurre:

| Caso | Qué pasa                                                                 | ¿Compila? |
| ---- | ------------------------------------------------------------------------ | :-------: |
| A    | `mostrarTipos()` sin `@Override` → crea un método nuevo (bug silencioso) |    Sí     |
| B    | `mostrarTipos()` con `@Override` → el compilador detecta el error        |    No     |
| C    | `@Overrid` (mal escrito) → anotación no reconocida                       |    No     |
| D    | `mostrarTipo(String texto)` con `@Override` → firma diferente            |    No     |

### Bloque 4 – toString()

Compara la salida de `println(objeto)` cuando **no** se sobrescribe `toString()` (sale algo críptico) frente a cuando **sí** se sobrescribe (sale información legible). También muestra cómo usar `super.toString()` para reutilizar la versión del padre.

### Bloque 5 – equals() vs ==

Crea dos objetos con los mismos datos y demuestra que:

- `==` devuelve `false` (son objetos distintos en memoria).
- `equals()` devuelve `true` (tienen el mismo `id`, gracias a nuestro override).

### Bloque 6 – hashCode()

Verifica que dos objetos "iguales" según `equals()` devuelven el **mismo `hashCode()`**, cumpliendo la regla de oro:

> _"Si `equals()` devuelve `true`, entonces `hashCode()` debe devolver el mismo valor."_

---

## Retos para practicar

Al final de `Main.java` encontrarás estos retos. Te recomiendo hacerlos en orden:

1. **Quita `@Override`** de `mostrarTipo()` en `CuentaBancaria` y cambia el nombre a `mostrarTipos()`. ¿Compila? ¿Hace lo esperado?
2. **Elimina la comprobación `instanceof`** del `equals()` de `CuentaBancaria`. Luego compara una cuenta con un `String`. ¿Qué ocurre?
3. **Borra el `hashCode()`** de `CuentaBancaria` y mete `cuenta1` y `cuenta2` en un `HashSet`. ¿Cuántos elementos hay?
4. **Crea una nueva clase** `DepositoPlazoFijo` que herede de `ProductoFinanciero`. Sobrescribe `toString()` y `mostrarTipo()`.
5. **Investiga:** ¿Qué devuelve `getClass().getSuperclass()` para un objeto de tipo `Object`?
6. **Sobrescribe `equals()`** en `CuentaAhorro` para que compare por `id` **y** por `limiteRetiro`.

---

## Preguntas frecuentes

**¿Necesito instalar alguna librería externa?**
No. El proyecto usa solo Java estándar.

**¿Qué versión de Java necesito?**
Java 17 o superior. El proyecto no usa características específicas de versiones recientes.

**¿Puedo modificar el código para experimentar?**
¡Sí! Ese es el objetivo. Rompe cosas, descomentalas, cambia valores y observa qué pasa.

---

## Licencia

Proyecto de uso educativo libre. Úsalo, modifícalo y compártelo como quieras.
