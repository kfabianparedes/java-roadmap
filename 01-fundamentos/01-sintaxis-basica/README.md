# Sintaxis Básica de Java

## 📖 ¿Qué es?
Los fundamentos del lenguaje Java: cómo se estructura un programa, tipos de datos, variables, operadores, estructuras de control, arrays, métodos y manejo de Strings.

---

## 🔑 Conceptos Clave

### 1. Estructura de un Programa Java

Todo programa en Java vive dentro de una **clase** y la ejecución comienza en el método `main`.

```java
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola Mundo!");
    }
}
```

| Elemento | Significado |
|---|---|
| `public` | Modificador de acceso: visible desde cualquier lugar |
| `class` | Palabra reservada para declarar una clase |
| `HolaMundo` | Nombre de la clase (**debe coincidir con el nombre del archivo**: `HolaMundo.java`) |
| `static` | El método pertenece a la clase, no a una instancia |
| `void` | No retorna ningún valor |
| `main` | Punto de entrada del programa |
| `String[] args` | Argumentos de línea de comandos |
| `System.out.println()` | Imprimir en consola con salto de línea |

#### Compilar y ejecutar:
```bash
javac HolaMundo.java   # Compila → genera HolaMundo.class
java HolaMundo          # Ejecuta
```

> 📌 **Nota:** Desde Java 11, puedes ejecutar directamente sin compilar:  
> `java HolaMundo.java`

---

### 2. Tipos de Datos Primitivos

Java tiene **8 tipos primitivos**. No son objetos, se almacenan directamente en memoria (stack).

| Tipo | Tamaño | Rango | Ejemplo |
|---|---|---|---|
| `byte` | 1 byte | -128 a 127 | `byte edad = 25;` |
| `short` | 2 bytes | -32,768 a 32,767 | `short año = 2026;` |
| `int` | 4 bytes | -2^31 a 2^31-1 | `int poblacion = 1000000;` |
| `long` | 8 bytes | -2^63 a 2^63-1 | `long distancia = 9999999999L;` |
| `float` | 4 bytes | ~7 dígitos decimales | `float precio = 19.99f;` |
| `double` | 8 bytes | ~15 dígitos decimales | `double pi = 3.14159265;` |
| `boolean` | 1 bit* | `true` o `false` | `boolean activo = true;` |
| `char` | 2 bytes | Un carácter Unicode | `char letra = 'A';` |

> ⚠️ `long` requiere el sufijo `L`, `float` requiere el sufijo `f`.

#### Wrapper Classes (Tipos de referencia)
Cada primitivo tiene su clase wrapper para usarlos como objetos:

| Primitivo | Wrapper |
|---|---|
| `int` | `Integer` |
| `double` | `Double` |
| `boolean` | `Boolean` |
| `char` | `Character` |
| `long` | `Long` |
| `float` | `Float` |
| `byte` | `Byte` |
| `short` | `Short` |

```java
// Autoboxing: primitivo → wrapper (automático)
Integer numero = 42;

// Unboxing: wrapper → primitivo (automático)
int valor = numero;

// ¿Cuándo usar wrappers?
// - Collections (List<Integer>, no List<int>)
// - Cuando el valor puede ser null
// - APIs que requieren objetos
```

---

### 3. Variables y Constantes

```java
// Variable: su valor puede cambiar
int edad = 25;
edad = 26; // ✅ permitido

// Constante: su valor NO puede cambiar (usar UPPER_SNAKE_CASE)
final double PI = 3.14159265;
// PI = 3.14; // ❌ Error de compilación

// var: inferencia de tipo (Java 10+)
var nombre = "Juan";        // Java infiere que es String
var numeros = List.of(1,2,3); // Java infiere List<Integer>
// var solo funciona en variables locales, NO en atributos de clase
```

#### Convenciones de nombres:
| Elemento | Convención | Ejemplo |
|---|---|---|
| Variables | camelCase | `miVariable`, `nombreCompleto` |
| Constantes | UPPER_SNAKE_CASE | `MAX_INTENTOS`, `PI` |
| Clases | PascalCase | `MiClase`, `CuentaBancaria` |
| Métodos | camelCase | `calcularTotal()`, `obtenerNombre()` |
| Paquetes | minúsculas | `com.empresa.proyecto` |

---

### 4. Operadores

#### Aritméticos
```java
int a = 10, b = 3;
a + b   // 13   → Suma
a - b   // 7    → Resta
a * b   // 30   → Multiplicación
a / b   // 3    → División entera (trunca el decimal)
a % b   // 1    → Módulo (residuo)

// Cuidado con la división entera:
10 / 3      // = 3 (no 3.33)
10.0 / 3    // = 3.333... (al menos un operando debe ser double)
```

#### Asignación
```java
int x = 10;
x += 5;   // x = x + 5  → 15
x -= 3;   // x = x - 3  → 12
x *= 2;   // x = x * 2  → 24
x /= 4;   // x = x / 4  → 6
x %= 4;   // x = x % 4  → 2
```

#### Incremento y Decremento
```java
int i = 5;
i++;    // Post-incremento: usa el valor y LUEGO incrementa
++i;    // Pre-incremento: incrementa PRIMERO y luego usa el valor
i--;    // Post-decremento
--i;    // Pre-decremento

// Diferencia práctica:
int a = 5;
int b = a++;  // b = 5, a = 6 (asigna primero, incrementa después)
int c = ++a;  // c = 7, a = 7 (incrementa primero, asigna después)
```

#### Comparación (retornan boolean)
```java
a == b   // Igual a
a != b   // Diferente de
a > b    // Mayor que
a < b    // Menor que
a >= b   // Mayor o igual
a <= b   // Menor o igual
```

#### Lógicos
```java
true && false   // AND → false (ambos deben ser true)
true || false   // OR  → true  (al menos uno true)
!true           // NOT → false (invierte el valor)

// Short-circuit: Java no evalúa el segundo operando si no es necesario
// && → si el primero es false, no evalúa el segundo
// || → si el primero es true, no evalúa el segundo
```

#### Ternario
```java
int edad = 20;
String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";
// Es un if-else en una sola línea
```

---

### 5. Casting de Tipos

```java
// Casting implícito (automático): de menor a mayor, no hay pérdida de datos
int entero = 100;
double decimal = entero;  // 100.0 (int → double automático)
// byte → short → int → long → float → double

// Casting explícito (manual): de mayor a menor, puede haber pérdida
double precio = 19.99;
int precioEntero = (int) precio;  // 19 (se pierde el .99)

// Parsing: String → número
int numero = Integer.parseInt("42");
double valor = Double.parseDouble("3.14");
String texto = String.valueOf(42);  // número → String
```

---

### 6. Estructuras de Control

#### if / else if / else
```java
int nota = 85;

if (nota >= 90) {
    System.out.println("Sobresaliente");
} else if (nota >= 80) {
    System.out.println("Notable");
} else if (nota >= 60) {
    System.out.println("Aprobado");
} else {
    System.out.println("Reprobado");
}
```

#### switch (clásico)
```java
int dia = 3;

switch (dia) {
    case 1:
        System.out.println("Lunes");
        break;  // ⚠️ Sin break, cae al siguiente case (fall-through)
    case 2:
        System.out.println("Martes");
        break;
    case 3:
        System.out.println("Miércoles");
        break;
    default:
        System.out.println("Otro día");
}
```

#### switch expressions (Java 14+ ✨)
```java
int dia = 3;

String nombreDia = switch (dia) {
    case 1 -> "Lunes";
    case 2 -> "Martes";
    case 3 -> "Miércoles";
    case 4 -> "Jueves";
    case 5 -> "Viernes";
    case 6, 7 -> "Fin de semana";  // Múltiples valores
    default -> "Día inválido";
};
// No necesita break, retorna un valor directamente
```

---

### 7. Bucles

#### for clásico
```java
for (int i = 0; i < 5; i++) {
    System.out.println("Iteración: " + i);
}
// Salida: 0, 1, 2, 3, 4
```

#### for-each (enhanced for)
```java
String[] frutas = {"Manzana", "Banana", "Cereza"};

for (String fruta : frutas) {
    System.out.println(fruta);
}
// Ideal para recorrer arrays y colecciones
```

#### while
```java
int contador = 0;

while (contador < 5) {
    System.out.println("Contador: " + contador);
    contador++;
}
// Primero evalúa la condición, luego ejecuta
```

#### do-while
```java
int contador = 0;

do {
    System.out.println("Contador: " + contador);
    contador++;
} while (contador < 5);
// Ejecuta al menos UNA vez, luego evalúa la condición
```

#### break y continue
```java
// break: sale del bucle completamente
for (int i = 0; i < 10; i++) {
    if (i == 5) break;  // Sale cuando i es 5
    System.out.println(i);  // Imprime: 0, 1, 2, 3, 4
}

// continue: salta a la siguiente iteración
for (int i = 0; i < 10; i++) {
    if (i % 2 == 0) continue;  // Salta los pares
    System.out.println(i);  // Imprime: 1, 3, 5, 7, 9
}
```

---

### 8. Arrays

```java
// Declaración y creación
int[] numeros = new int[5];           // Array de 5 enteros (inicializados en 0)
String[] nombres = {"Ana", "Luis", "María"};  // Inicialización directa

// Acceso por índice (0-indexed)
numeros[0] = 10;
numeros[1] = 20;
System.out.println(numeros[0]);  // 10
System.out.println(nombres.length); // 3 (propiedad, no método)

// Recorrer
for (int i = 0; i < numeros.length; i++) {
    System.out.println(numeros[i]);
}

// Con for-each
for (int num : numeros) {
    System.out.println(num);
}

// Matrices (arrays multidimensionales)
int[][] matriz = {
    {1, 2, 3},
    {4, 5, 6},
    {7, 8, 9}
};
System.out.println(matriz[1][2]); // 6 (fila 1, columna 2)

// java.util.Arrays — utilidades
import java.util.Arrays;
Arrays.sort(numeros);                     // Ordenar
Arrays.toString(numeros);                 // Convertir a String para imprimir
Arrays.equals(numeros, otroArray);        // Comparar arrays
Arrays.fill(numeros, 0);                  // Llenar con un valor
```

---

### 9. Métodos

```java
public class Calculadora {

    // Método con retorno
    public static int sumar(int a, int b) {
        return a + b;
    }

    // Método sin retorno (void)
    public static void saludar(String nombre) {
        System.out.println("Hola, " + nombre);
    }

    // Sobrecarga de métodos (mismo nombre, diferentes parámetros)
    public static double sumar(double a, double b) {
        return a + b;
    }

    public static int sumar(int a, int b, int c) {
        return a + b + c;
    }

    // Método con varargs (número variable de argumentos)
    public static int sumarTodos(int... numeros) {
        int total = 0;
        for (int num : numeros) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        System.out.println(sumar(5, 3));        // 8 (int)
        System.out.println(sumar(5.0, 3.0));    // 8.0 (double)
        System.out.println(sumar(1, 2, 3));     // 6 (tres ints)
        System.out.println(sumarTodos(1,2,3,4,5)); // 15 (varargs)
        saludar("Juan");                        // Hola, Juan
    }
}
```

---

### 10. Strings

Los Strings en Java son **inmutables** — cada modificación crea un nuevo objeto.

```java
// Creación
String nombre = "Juan";           // String literal (usa String Pool)
String otro = new String("Juan"); // Nuevo objeto (no recomendado)

// Métodos útiles
nombre.length()                  // 4
nombre.charAt(0)                 // 'J'
nombre.toUpperCase()             // "JUAN"
nombre.toLowerCase()             // "juan"
nombre.trim()                    // Elimina espacios al inicio y final
nombre.strip()                   // Igual que trim pero con Unicode (Java 11+)
nombre.contains("ua")           // true
nombre.startsWith("Ju")         // true
nombre.endsWith("an")           // true
nombre.indexOf("a")             // 2 (primera ocurrencia)
nombre.substring(0, 2)          // "Ju" (desde 0, hasta 2 exclusive)
nombre.replace("Juan", "Ana")   // "Ana"
nombre.isEmpty()                // false
nombre.isBlank()                // false (Java 11+ — detecta solo espacios)
nombre.equals("Juan")           // true ⚠️ SIEMPRE usar equals(), NUNCA ==

// Comparación
String a = "Hola";
String b = "Hola";
a == b          // true (mismo literal en String Pool, pero NO confiable)
a.equals(b)     // true ✅ SIEMPRE usar esto
a.equalsIgnoreCase("hola") // true (ignora mayúsculas/minúsculas)

// Concatenación
String saludo = "Hola" + " " + "Mundo";         // Con operador +
String saludo2 = String.format("Hola %s, tienes %d años", "Juan", 25);
String saludo3 = "Hola %s, tienes %d años".formatted("Juan", 25); // Java 15+

// Text Blocks (Java 13+ ✨)
String json = """
        {
            "nombre": "Juan",
            "edad": 25,
            "activo": true
        }
        """;

// StringBuilder — Para múltiples concatenaciones (mutable, más eficiente)
StringBuilder sb = new StringBuilder();
sb.append("Hola");
sb.append(" ");
sb.append("Mundo");
String resultado = sb.toString(); // "Hola Mundo"
// Usar StringBuilder cuando concatenas en bucles
```

---

### 11. Entrada de Datos con Scanner

```java
import java.util.Scanner;

public class EntradaDatos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa tu nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingresa tu edad: ");
        int edad = scanner.nextInt();

        System.out.print("Ingresa tu salario: ");
        double salario = scanner.nextDouble();

        System.out.printf("Hola %s, tienes %d años y ganas %.2f%n",
                nombre, edad, salario);

        scanner.close(); // Siempre cerrar el Scanner
    }
}
```

> ⚠️ **Gotcha conocido:** Después de `nextInt()` o `nextDouble()`, si usas `nextLine()`, debes agregar un `scanner.nextLine()` extra para consumir el salto de línea pendiente.

---

## ✅ Checklist de Progreso

- [x] Estructura de un programa Java (`public class`, `main method`)
- [x] Compilar y ejecutar desde la terminal
- [x] Tipos de datos primitivos (8 tipos)
- [x] Wrapper classes y autoboxing
- [x] Variables, constantes (`final`) y `var`
- [x] Operadores (aritméticos, lógicos, comparación, asignación, ternario)
- [x] Casting de tipos (implícito y explícito)
- [x] `if / else if / else`
- [x] `switch` clásico y switch expressions (Java 14+)
- [x] Bucles: `for`, `for-each`, `while`, `do-while`
- [x] `break` y `continue`
- [x] Arrays y matrices multidimensionales
- [x] `java.util.Arrays` (sort, toString, equals, fill)
- [x] Métodos: declaración, parámetros, retorno, varargs
- [x] Sobrecarga de métodos (method overloading)
- [x] Strings: inmutabilidad, métodos útiles, `equals()` vs `==`
- [x] `StringBuilder`
- [x] Text Blocks (Java 13+)
- [x] `String.format()` y `formatted()`
- [x] Entrada de datos con `Scanner`

---

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

---

## 🔗 Referencias

- [Java Documentation — The Java Tutorials](https://docs.oracle.com/javase/tutorial/)
- [Baeldung — Java Basics](https://www.baeldung.com/java-tutorial)
- [Java Language Specification](https://docs.oracle.com/javase/specs/jls/se17/html/index.html)
