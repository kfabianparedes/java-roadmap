# Programación Reactiva y Concurrencia

## 📖 ¿Qué es?
La programación reactiva y la concurrencia permiten construir aplicaciones de alto rendimiento que manejan miles de peticiones simultáneas — esencial en fintech para procesamiento de transacciones en tiempo real.

## 🔑 Conceptos Clave

### Concurrencia en Java
- [ ] `Thread` — Creación y gestión de hilos
- [ ] `Runnable` vs `Callable`
- [ ] `synchronized` y locks
- [ ] `ExecutorService` y Thread Pools
- [ ] `CompletableFuture` — Programación asíncrona
  - [ ] `thenApply`, `thenAccept`, `thenCompose`
  - [ ] `allOf`, `anyOf`
  - [ ] Exception handling asíncrono
- [ ] Colecciones concurrentes (`ConcurrentHashMap`, `CopyOnWriteArrayList`)
- [ ] `AtomicInteger`, `AtomicReference`

### Virtual Threads (Java 21)
- [ ] ¿Qué son los Virtual Threads?
- [ ] Diferencia con Platform Threads
- [ ] `Thread.ofVirtual().start()`
- [ ] `Executors.newVirtualThreadPerTaskExecutor()`
- [ ] Impacto en Spring Boot 3.2+
- [ ] Cuándo usarlos vs threads tradicionales

### Spring WebFlux
- [ ] ¿Qué es programación reactiva?
- [ ] Reactive Streams specification
- [ ] Project Reactor: `Mono<T>` y `Flux<T>`
- [ ] Operadores: `map`, `flatMap`, `filter`, `zip`
- [ ] `WebClient` — Cliente HTTP reactivo
- [ ] R2DBC — Acceso reactivo a base de datos
- [ ] Spring MVC vs Spring WebFlux — Cuándo usar cada uno

### Patrones de Concurrencia
- [ ] Producer-Consumer
- [ ] Future/Promise
- [ ] Actor model (conocimiento conceptual)
- [ ] Backpressure — Manejo de sobrecarga

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Project Reactor Reference](https://projectreactor.io/docs/core/release/reference/)
- [Spring WebFlux Documentation](https://docs.spring.io/spring-framework/docs/current/reference/html/web-reactive.html)
- [Baeldung — Java Concurrency](https://www.baeldung.com/java-concurrency)
- [JEP 444: Virtual Threads](https://openjdk.org/jeps/444)
