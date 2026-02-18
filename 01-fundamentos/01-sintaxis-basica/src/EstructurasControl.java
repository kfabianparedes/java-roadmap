/**
 * EstructurasControl.java
 *
 * Demuestra: if/else, switch, switch expressions (Java 14+),
 * bucles (for, for-each, while, do-while), break y continue.
 *
 * Ejecutar: java EstructurasControl.java
 */
public class EstructurasControl {
  public static void main(String[] args) {
    System.out.println("=== ESTRUCTURAS DE CONTROL ===\n");

    // ─── 1. IF / ELSE IF / ELSE ───
    System.out.println("--- 1. IF / ELSE IF / ELSE ---");
    int nota = 85;

    if (nota >= 90) {
      System.out.println("Nota " + nota + " → Sobresaliente (A)");
    } else if (nota >= 80) {
      System.out.println("Nota " + nota + " → Notable (B)");
    } else if (nota >= 70) {
      System.out.println("Nota " + nota + " → Bueno (C)");
    } else if (nota >= 60) {
      System.out.println("Nota " + nota + " → Aprobado (D)");
    } else {
      System.out.println("Nota " + nota + " → Reprobado (F)");
    }

    // ─── 2. SWITCH CLÁSICO ───
    System.out.println("\n--- 2. SWITCH CLÁSICO ---");
    int diaSemana = 3;

    switch (diaSemana) {
      case 1:
        System.out.println("Lunes");
        break;
      case 2:
        System.out.println("Martes");
        break;
      case 3:
        System.out.println("Miércoles");
        break;
      case 4:
        System.out.println("Jueves");
        break;
      case 5:
        System.out.println("Viernes");
        break;
      case 6:
      case 7:
        System.out.println("Fin de semana");
        break;
      default:
        System.out.println("Día inválido");
    }

    // ─── 3. SWITCH EXPRESSIONS (Java 14+) ───
    System.out.println("\n--- 3. SWITCH EXPRESSIONS (Java 14+) ---");
    String nombreDia = switch (diaSemana) {
      case 1 -> "Lunes";
      case 2 -> "Martes";
      case 3 -> "Miércoles";
      case 4 -> "Jueves";
      case 5 -> "Viernes";
      case 6, 7 -> "Fin de semana";
      default -> "Día inválido";
    };
    System.out.println("Día " + diaSemana + " → " + nombreDia);

    // Switch con bloques de código
    String tipoDia = switch (diaSemana) {
      case 1, 2, 3, 4, 5 -> {
        System.out.println("  (Es un día laboral)");
        yield "Laboral"; // 'yield' retorna el valor en un bloque
      }
      case 6, 7 -> {
        System.out.println("  (Es fin de semana)");
        yield "Descanso";
      }
      default -> "Inválido";
    };
    System.out.println("Tipo de día: " + tipoDia);

    // ─── 4. BUCLE FOR ───
    System.out.println("\n--- 4. BUCLE FOR ---");
    System.out.print("Contando del 1 al 5: ");
    for (int i = 1; i <= 5; i++) {
      System.out.print(i + " ");
    }
    System.out.println();

    // Contando hacia atrás
    System.out.print("Cuenta regresiva: ");
    for (int i = 5; i >= 1; i--) {
      System.out.print(i + " ");
    }
    System.out.println("¡Despegue! 🚀");

    // ─── 5. FOR-EACH ───
    System.out.println("\n--- 5. FOR-EACH ---");
    String[] lenguajes = { "Java", "Python", "JavaScript", "Go", "Rust" };
    System.out.println("Lenguajes de programación:");
    for (String lenguaje : lenguajes) {
      System.out.println("  → " + lenguaje);
    }

    // ─── 6. WHILE ───
    System.out.println("\n--- 6. WHILE ---");
    int contador = 1;
    int suma = 0;
    while (contador <= 10) {
      suma += contador;
      contador++;
    }
    System.out.println("Suma del 1 al 10 = " + suma);

    // ─── 7. DO-WHILE ───
    System.out.println("\n--- 7. DO-WHILE ---");
    int intentos = 0;
    do {
      intentos++;
      System.out.println("  Intento #" + intentos);
    } while (intentos < 3);
    System.out.println("Total de intentos: " + intentos);

    // ─── 8. BREAK Y CONTINUE ───
    System.out.println("\n--- 8. BREAK ---");
    System.out.print("Buscando el número 7: ");
    for (int i = 1; i <= 20; i++) {
      if (i == 7) {
        System.out.println("¡Encontrado en posición " + i + "!");
        break; // Sale del bucle
      }
      System.out.print(i + " ");
    }

    System.out.println("\n--- 9. CONTINUE ---");
    System.out.print("Números impares del 1 al 10: ");
    for (int i = 1; i <= 10; i++) {
      if (i % 2 == 0)
        continue; // Salta los pares
      System.out.print(i + " ");
    }
    System.out.println();

    System.out.println("\n" + "=".repeat(40));
    System.out.println("✅ ¡Programa ejecutado exitosamente!");
  }
}
