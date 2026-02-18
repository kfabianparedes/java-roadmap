/**
 * HolaMundo.java
 * 
 * Primer programa en Java.
 * Demuestra la estructura básica de un programa Java.
 * 
 * Compilar: javac HolaMundo.java
 * Ejecutar: java HolaMundo
 * O directamente: java HolaMundo.java (Java 11+)
 */
public class HolaMundo {
    public static void main(String[] args) {
        System.out.println("¡Hola Mundo desde Java 17!");
        System.out.println("=".repeat(40));

        // 1. Tipos de datos primitivos
        System.out.println("\n--- TIPOS DE DATOS PRIMITIVOS ---");
        byte edad = 25;
        short año = 2026;
        int poblacion = 33_000_000;         // Se pueden usar _ para legibilidad
        long distanciaLuz = 9_460_730_472_580_800L; // Requiere sufijo L
        float precio = 19.99f;              // Requiere sufijo f
        double pi = 3.14159265358979;
        boolean esJavaDivertido = true;
        char inicial = 'J';

        System.out.println("Edad: " + edad);
        System.out.println("Año: " + año);
        System.out.println("Población: " + poblacion);
        System.out.println("Distancia luz (km): " + distanciaLuz);
        System.out.println("Precio: " + precio);
        System.out.println("PI: " + pi);
        System.out.println("¿Java es divertido?: " + esJavaDivertido);
        System.out.println("Inicial: " + inicial);

        // 2. Variables y constantes
        System.out.println("\n--- VARIABLES Y CONSTANTES ---");
        int contador = 0;
        contador = 10;  // Se puede cambiar
        System.out.println("Contador: " + contador);

        final double GRAVEDAD = 9.81;
        // GRAVEDAD = 10; // ❌ Error: no se puede reasignar una constante
        System.out.println("Gravedad (constante): " + GRAVEDAD);

        // var - inferencia de tipo (Java 10+)
        var nombre = "Juan";    // Java infiere String
        var numero = 42;        // Java infiere int
        System.out.println("Nombre (var): " + nombre + " | Tipo: String");
        System.out.println("Número (var): " + numero + " | Tipo: int");

        // 3. Operadores
        System.out.println("\n--- OPERADORES ---");
        int a = 10, b = 3;
        System.out.println(a + " + " + b + " = " + (a + b));
        System.out.println(a + " - " + b + " = " + (a - b));
        System.out.println(a + " * " + b + " = " + (a * b));
        System.out.println(a + " / " + b + " = " + (a / b) + " (división entera)");
        System.out.println(a + " / " + b + ".0 = " + (a / (double) b) + " (división real)");
        System.out.println(a + " % " + b + " = " + (a % b) + " (módulo)");

        // Operador ternario
        String resultado = (edad >= 18) ? "Mayor de edad" : "Menor de edad";
        System.out.println("Con " + edad + " años → " + resultado);

        // 4. Casting
        System.out.println("\n--- CASTING ---");
        int entero = 100;
        double decimal = entero;    // Implícito (int → double)
        System.out.println("Casting implícito: " + entero + " → " + decimal);

        double precioOriginal = 19.99;
        int precioRedondeado = (int) precioOriginal;  // Explícito (double → int)
        System.out.println("Casting explícito: " + precioOriginal + " → " + precioRedondeado);

        // Parsing
        int parseado = Integer.parseInt("42");
        double parseadoDouble = Double.parseDouble("3.14");
        System.out.println("Parsed int: " + parseado);
        System.out.println("Parsed double: " + parseadoDouble);

        System.out.println("\n" + "=".repeat(40));
        System.out.println("✅ ¡Programa ejecutado exitosamente!");
    }
}
