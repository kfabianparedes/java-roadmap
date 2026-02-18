import java.util.Arrays;

/**
 * ArraysYMetodos.java
 *
 * Demuestra: Arrays, matrices, métodos, sobrecarga,
 * varargs y la clase Arrays.
 *
 * Ejecutar: java ArraysYMetodos.java
 */
public class ArraysYMetodos {

  // ─── MÉTODOS ───

  // Método con retorno
  public static int sumar(int a, int b) {
    return a + b;
  }

  // Sobrecarga: mismo nombre, diferentes parámetros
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

  // Método void (sin retorno)
  public static void imprimirArray(String titulo, int[] array) {
    System.out.println(titulo + ": " + Arrays.toString(array));
  }

  // Método que retorna un array
  public static int[] generarFibonacci(int n) {
    int[] fib = new int[n];
    if (n >= 1)
      fib[0] = 0;
    if (n >= 2)
      fib[1] = 1;
    for (int i = 2; i < n; i++) {
      fib[i] = fib[i - 1] + fib[i - 2];
    }
    return fib;
  }

  // Método para encontrar el máximo en un array
  public static int encontrarMaximo(int[] array) {
    int max = array[0];
    for (int i = 1; i < array.length; i++) {
      if (array[i] > max) {
        max = array[i];
      }
    }
    return max;
  }

  // Método para calcular el promedio
  public static double calcularPromedio(int[] array) {
    int suma = sumarTodos(array);
    return (double) suma / array.length;
  }

  // ─── MÉTODO PRINCIPAL ───

  public static void main(String[] args) {
    System.out.println("=== ARRAYS Y MÉTODOS ===\n");

    // ─── 1. ARRAYS ───
    System.out.println("--- 1. CREACIÓN DE ARRAYS ---");

    // Declaración con tamaño fijo
    int[] numeros = new int[5]; // [0, 0, 0, 0, 0] por defecto
    numeros[0] = 10;
    numeros[1] = 20;
    numeros[2] = 30;
    numeros[3] = 40;
    numeros[4] = 50;
    imprimirArray("Números", numeros);

    // Declaración con inicialización directa
    String[] frutas = { "Manzana", "Banana", "Cereza", "Durazno", "Uva" };
    System.out.println("Frutas: " + Arrays.toString(frutas));
    System.out.println("Cantidad de frutas: " + frutas.length);
    System.out.println("Primera fruta: " + frutas[0]);
    System.out.println("Última fruta: " + frutas[frutas.length - 1]);

    // ─── 2. RECORRER ARRAYS ───
    System.out.println("\n--- 2. RECORRER ARRAYS ---");

    System.out.println("Con for clásico:");
    for (int i = 0; i < frutas.length; i++) {
      System.out.println("  [" + i + "] " + frutas[i]);
    }

    System.out.println("Con for-each:");
    for (String fruta : frutas) {
      System.out.println("  → " + fruta);
    }

    // ─── 3. JAVA.UTIL.ARRAYS ───
    System.out.println("\n--- 3. UTILIDADES DE ARRAYS ---");

    int[] desordenado = { 45, 12, 78, 3, 56, 23, 91 };
    imprimirArray("Original", desordenado);

    // Ordenar
    int[] ordenado = Arrays.copyOf(desordenado, desordenado.length);
    Arrays.sort(ordenado);
    imprimirArray("Ordenado", ordenado);

    // Llenar
    int[] lleno = new int[5];
    Arrays.fill(lleno, 7);
    imprimirArray("Llenado con 7", lleno);

    // Comparar
    int[] copia = Arrays.copyOf(numeros, numeros.length);
    System.out.println("¿numeros == copia? " + Arrays.equals(numeros, copia)); // true

    // Buscar (requiere array ordenado)
    int indice = Arrays.binarySearch(ordenado, 56);
    System.out.println("56 está en el índice: " + indice + " (del array ordenado)");

    // ─── 4. MATRICES ───
    System.out.println("\n--- 4. MATRICES (Arrays 2D) ---");

    int[][] matriz = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    System.out.println("Matriz 3x3:");
    for (int i = 0; i < matriz.length; i++) {
      System.out.print("  ");
      for (int j = 0; j < matriz[i].length; j++) {
        System.out.printf("%3d", matriz[i][j]);
      }
      System.out.println();
    }
    System.out.println("Elemento [1][2] = " + matriz[1][2]); // 6

    // ─── 5. MÉTODOS Y SOBRECARGA ───
    System.out.println("\n--- 5. MÉTODOS Y SOBRECARGA ---");
    System.out.println("sumar(5, 3)       = " + sumar(5, 3)); // int
    System.out.println("sumar(5.5, 3.3)   = " + sumar(5.5, 3.3)); // double
    System.out.println("sumar(1, 2, 3)    = " + sumar(1, 2, 3)); // tres ints
    System.out.println("sumarTodos(1..10) = " + sumarTodos(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

    // ─── 6. MÉTODOS CON ARRAYS ───
    System.out.println("\n--- 6. MÉTODOS CON ARRAYS ---");

    int[] datos = { 85, 92, 78, 95, 88, 76, 91 };
    imprimirArray("Notas", datos);
    System.out.println("Máximo: " + encontrarMaximo(datos));
    System.out.printf("Promedio: %.2f%n", calcularPromedio(datos));

    // Fibonacci
    int[] fibonacci = generarFibonacci(10);
    imprimirArray("Fibonacci (10)", fibonacci);

    System.out.println("\n" + "=".repeat(40));
    System.out.println("✅ ¡Programa ejecutado exitosamente!");
  }
}
