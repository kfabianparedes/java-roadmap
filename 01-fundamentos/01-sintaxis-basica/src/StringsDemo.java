/**
 * StringsDemo.java
 *
 * Demuestra: Strings, inmutabilidad, métodos útiles,
 * StringBuilder, Text Blocks, String.format() y comparaciones.
 *
 * Ejecutar: java StringsDemo.java
 */
public class StringsDemo {
  public static void main(String[] args) {
    System.out.println("=== STRINGS EN JAVA ===\n");

    // ─── 1. CREACIÓN ───
    System.out.println("--- 1. CREACIÓN DE STRINGS ---");
    String nombre = "Juan Carlos"; // String literal (String Pool)
    String saludo = "Hola Mundo";
    System.out.println("Nombre: " + nombre);
    System.out.println("Saludo: " + saludo);

    // ─── 2. INMUTABILIDAD ───
    System.out.println("\n--- 2. INMUTABILIDAD ---");
    String original = "Hola";
    String modificado = original.concat(" Mundo");
    System.out.println("Original (no cambia): " + original); // "Hola"
    System.out.println("Nuevo String creado:  " + modificado); // "Hola Mundo"

    // ─── 3. MÉTODOS ÚTILES ───
    System.out.println("\n--- 3. MÉTODOS ÚTILES ---");
    String texto = "  Java es increíble  ";

    System.out.println("Texto original: '" + texto + "'");
    System.out.println("length():       " + texto.length());
    System.out.println("trim():         '" + texto.trim() + "'");
    System.out.println("strip():        '" + texto.strip() + "'"); // Java 11+
    System.out.println("toUpperCase():  " + texto.trim().toUpperCase());
    System.out.println("toLowerCase():  " + texto.trim().toLowerCase());

    String email = "usuario@ejemplo.com";
    System.out.println("\nEmail: " + email);
    System.out.println("charAt(0):      " + email.charAt(0));
    System.out.println("indexOf('@'):   " + email.indexOf('@'));
    System.out.println("contains('@'):  " + email.contains("@"));
    System.out.println("startsWith('u'):" + email.startsWith("u"));
    System.out.println("endsWith('.com'):" + email.endsWith(".com"));
    System.out.println("substring(0,7): " + email.substring(0, 7));
    System.out.println("replace:        " + email.replace("ejemplo", "gmail"));
    System.out.println("isEmpty():      " + email.isEmpty());
    System.out.println("isBlank():      " + email.isBlank()); // Java 11+

    // split
    System.out.println("\n--- split ---");
    String csv = "Java,Python,JavaScript,Go,Rust";
    String[] lenguajes = csv.split(",");
    for (int i = 0; i < lenguajes.length; i++) {
      System.out.println("  [" + i + "] " + lenguajes[i]);
    }

    // join
    String unido = String.join(" | ", lenguajes);
    System.out.println("join: " + unido);

    // repeat (Java 11+)
    System.out.println("repeat: " + "⭐".repeat(5));

    // lines (Java 11+)
    String multilinea = "Línea 1\nLínea 2\nLínea 3";
    System.out.println("\nlines():");
    multilinea.lines().forEach(linea -> System.out.println("  → " + linea));

    // ─── 4. COMPARACIÓN DE STRINGS ───
    System.out.println("\n--- 4. COMPARACIÓN DE STRINGS ---");
    String a = "Hola";
    String b = "Hola";
    String c = new String("Hola");

    System.out.println("a = \"Hola\", b = \"Hola\", c = new String(\"Hola\")");
    System.out.println("a == b:              " + (a == b)); // true (mismo literal)
    System.out.println("a == c:              " + (a == c)); // false (diferente objeto)
    System.out.println("a.equals(b):         " + a.equals(b)); // true ✅
    System.out.println("a.equals(c):         " + a.equals(c)); // true ✅
    System.out.println("a.equalsIgnoreCase(\"hola\"): " + a.equalsIgnoreCase("hola")); // true

    System.out.println("\n⚠️  SIEMPRE usar .equals() para comparar Strings, NUNCA ==");

    // ─── 5. CONCATENACIÓN Y FORMATO ───
    System.out.println("\n--- 5. CONCATENACIÓN Y FORMATO ---");
    String nombreUsuario = "Juan";
    int edad = 25;
    double salario = 3500.50;

    // Concatenación con +
    String msg1 = "Hola " + nombreUsuario + ", tienes " + edad + " años";
    System.out.println("Con +: " + msg1);

    // String.format()
    String msg2 = String.format("Hola %s, tienes %d años y ganas $%.2f",
        nombreUsuario, edad, salario);
    System.out.println("format(): " + msg2);

    // .formatted() — Java 15+
    String msg3 = "Hola %s, tienes %d años y ganas $%.2f"
        .formatted(nombreUsuario, edad, salario);
    System.out.println("formatted(): " + msg3);

    // printf (imprime directamente, no retorna String)
    System.out.printf("printf(): Hola %s, tienes %d años y ganas $%.2f%n",
        nombreUsuario, edad, salario);

    // Formatos comunes:
    // %s → String
    // %d → int/long
    // %f → float/double
    // %.2f → double con 2 decimales
    // %n → salto de línea (platform-independent)
    // %10s → String con padding de 10 caracteres

    // ─── 6. TEXT BLOCKS (Java 13+) ───
    System.out.println("\n--- 6. TEXT BLOCKS (Java 13+) ---");
    String json = """
        {
            "nombre": "Juan",
            "edad": 25,
            "lenguajes": ["Java", "Python"],
            "activo": true
        }
        """;
    System.out.println("JSON con Text Block:");
    System.out.println(json);

    String html = """
        <html>
            <body>
                <h1>Hola %s</h1>
                <p>Tienes %d años</p>
            </body>
        </html>
        """.formatted(nombreUsuario, edad);
    System.out.println("HTML con Text Block + formatted():");
    System.out.println(html);

    // ─── 7. STRINGBUILDER ───
    System.out.println("--- 7. STRINGBUILDER ---");

    // ❌ Mala práctica: concatenar Strings en un bucle
    // String resultado = "";
    // for (int i = 0; i < 1000; i++) {
    // resultado += i; // Crea un nuevo String en cada iteración
    // }

    // ✅ Buena práctica: usar StringBuilder
    StringBuilder sb = new StringBuilder();
    sb.append("Hola");
    sb.append(" ");
    sb.append("Mundo");
    sb.append("!");
    System.out.println("StringBuilder: " + sb.toString());

    // StringBuilder en un bucle
    StringBuilder tabla = new StringBuilder();
    tabla.append("Tabla del 5:\n");
    for (int i = 1; i <= 10; i++) {
      tabla.append("  5 x ").append(i).append(" = ").append(5 * i).append("\n");
    }
    System.out.println(tabla);

    // Otros métodos de StringBuilder
    StringBuilder sb2 = new StringBuilder("Hola Mundo");
    sb2.insert(5, "Bello "); // Insertar en posición
    System.out.println("insert: " + sb2);
    sb2.delete(5, 11); // Eliminar rango
    System.out.println("delete: " + sb2);
    sb2.reverse(); // Invertir
    System.out.println("reverse: " + sb2);

    System.out.println("\n" + "=".repeat(40));
    System.out.println("✅ ¡Programa ejecutado exitosamente!");
  }
}
