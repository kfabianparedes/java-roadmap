# Ejercicios Prácticos — Fase 2: Spring Boot

## 📋 Lista de Proyectos

### Proyecto 1: Todo App API
- [ ] CRUD completo de tareas
- [ ] Validaciones de entrada
- [ ] Manejo de errores global
- [ ] Documentación con Swagger
- [ ] Tests unitarios y de integración
- **Stack:** Spring Boot 3 + PostgreSQL + JPA + JUnit 5

### Proyecto 2: Sistema Bancario Básico
- [ ] Gestión de clientes
- [ ] Gestión de cuentas (ahorro, corriente)
- [ ] Depósitos y retiros
- [ ] Transferencias entre cuentas
- [ ] Historial de transacciones
- [ ] Validaciones de negocio (saldo suficiente, límites)
- **Stack:** Spring Boot 3 + PostgreSQL + JPA + Flyway + JUnit 5

### Proyecto 3: E-Commerce API
- [ ] Gestión de productos y categorías
- [ ] Gestión de clientes
- [ ] Carrito de compras
- [ ] Creación de órdenes
- [ ] Paginación y búsquedas
- [ ] DTOs con MapStruct
- **Stack:** Spring Boot 3 + PostgreSQL + JPA + MapStruct + Swagger

## 📁 Estructura de cada proyecto

```
proyecto-nombre/
├── README.md                ← Descripción y documentación
├── pom.xml                  ← Dependencias Maven
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/ejemplo/
│   │   │       ├── controller/
│   │   │       ├── service/
│   │   │       ├── repository/
│   │   │       ├── model/
│   │   │       ├── dto/
│   │   │       ├── exception/
│   │   │       └── config/
│   │   └── resources/
│   │       ├── application.yml
│   │       └── db/migration/
│   └── test/
│       └── java/
└── docs/
    └── api-design.md
```

## 📌 Notas

*Agregar reflexiones generales sobre los proyectos...*
