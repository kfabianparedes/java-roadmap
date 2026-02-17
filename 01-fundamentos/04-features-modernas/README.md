# Features Modernas de Java (8 - 17)

## 📖 ¿Qué es?
Características introducidas desde Java 8 hasta Java 17 que transformaron el lenguaje, haciéndolo más expresivo, conciso y funcional. Estas features son **esenciales** en entrevistas y código moderno.

## 🔑 Conceptos Clave

### Java 8 (2014) — La revolución
- [ ] Expresiones Lambda: `(params) -> expresion`
- [ ] Interfaces funcionales: `Function`, `Predicate`, `Consumer`, `Supplier`
- [ ] Anotación `@FunctionalInterface`
- [ ] Streams API: `filter`, `map`, `reduce`, `collect`, `flatMap`
- [ ] Streams paralelos
- [ ] `Optional<T>` — Manejo seguro de nulos
- [ ] Referencias a métodos (`::`)
- [ ] Default methods en interfaces
- [ ] API de fecha/hora: `LocalDate`, `LocalTime`, `LocalDateTime`, `ZonedDateTime`

### Java 9-10
- [ ] Métodos factory para colecciones: `List.of()`, `Set.of()`, `Map.of()`
- [ ] `var` — Inferencia de tipo local (Java 10)
- [ ] Mejoras en `Optional`: `ifPresentOrElse`, `or`, `stream`

### Java 11 (LTS)
- [ ] Métodos nuevos de String: `isBlank()`, `strip()`, `lines()`, `repeat()`
- [ ] `var` en parámetros lambda
- [ ] `HttpClient` API (reemplaza `HttpURLConnection`)
- [ ] `Files.readString()` y `Files.writeString()`

### Java 14-16
- [ ] **Switch Expressions**: `switch` con `->` y retorno de valor
- [ ] **Records**: Clases inmutables de datos `record Point(int x, int y) {}`
- [ ] **Text Blocks**: Strings multilínea con `"""`
- [ ] **Pattern Matching para instanceof**: `if (obj instanceof String s)`
- [ ] `NullPointerException` mejorado (Helpful NPE)

### Java 17 (LTS)
- [ ] **Sealed Classes**: `sealed class Shape permits Circle, Square`
- [ ] Pattern Matching mejorado para switch (preview)

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Java Language Updates — Oracle](https://docs.oracle.com/en/java/javase/17/language/java-language-changes.html)
- [Baeldung — New Features in Java](https://www.baeldung.com/java-17-new-features)
