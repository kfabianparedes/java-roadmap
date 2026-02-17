# Arquitectura y Patrones de Diseño

## 📖 ¿Qué es?
Los patrones de diseño y principios arquitectónicos son la base para escribir código mantenible, escalable y profesional. En banca y fintech, la arquitectura limpia no es opcional — es un requisito.

## 🔑 Conceptos Clave

### Principios SOLID
- [ ] **S** — Single Responsibility Principle (SRP)
- [ ] **O** — Open/Closed Principle (OCP)
- [ ] **L** — Liskov Substitution Principle (LSP)
- [ ] **I** — Interface Segregation Principle (ISP)
- [ ] **D** — Dependency Inversion Principle (DIP)

### Otros Principios
- [ ] DRY — Don't Repeat Yourself
- [ ] KISS — Keep It Simple, Stupid
- [ ] YAGNI — You Aren't Gonna Need It
- [ ] Composition over Inheritance
- [ ] Program to an interface, not an implementation

### Clean Architecture / Arquitectura Hexagonal
- [ ] ¿Qué es la Arquitectura Hexagonal? (Ports & Adapters)
- [ ] Capas:
  - [ ] **Domain** — Entidades y reglas de negocio
  - [ ] **Application** — Casos de uso (services)
  - [ ] **Infrastructure** — Adaptadores (DB, HTTP, messaging)
- [ ] Ports (interfaces) vs Adapters (implementaciones)
- [ ] Dirección de las dependencias (hacia adentro)
- [ ] Implementación en Spring Boot

### Design Patterns (más usados en la industria)

#### Creacionales
- [ ] **Builder** — Construcción de objetos complejos
- [ ] **Factory Method** — Crear objetos sin especificar la clase exacta
- [ ] **Abstract Factory** — Familia de objetos relacionados
- [ ] **Singleton** — Instancia única (y por qué evitarlo en Spring)

#### Estructurales
- [ ] **Adapter** — Compatibilidad entre interfaces
- [ ] **Decorator** — Agregar extensiones dinámicamente
- [ ] **Facade** — Simplificar una interfaz compleja

#### De Comportamiento
- [ ] **Strategy** — Algoritmos intercambiables en runtime
- [ ] **Observer** — Notificación de eventos
- [ ] **Template Method** — Esqueleto de algoritmo con pasos personalizables
- [ ] **Chain of Responsibility** — Cadena de manejadores

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Refactoring Guru — Design Patterns](https://refactoring.guru/design-patterns)
- [Clean Architecture (Robert C. Martin)](https://blog.cleancoder.com/uncle-bob/2012/08/13/the-clean-architecture.html)
- [Baeldung — Design Patterns in Java](https://www.baeldung.com/design-patterns-series)
