# Persistencia de Datos con JPA e Hibernate

## 📖 ¿Qué es?
JPA (Java Persistence API) es la especificación estándar de Java para mapeo objeto-relacional (ORM). Hibernate es la implementación más popular. Spring Data JPA simplifica enormemente el acceso a datos.

## 🔑 Conceptos Clave

### SQL Fundamentals
- [ ] `SELECT`, `INSERT`, `UPDATE`, `DELETE`
- [ ] `WHERE`, `ORDER BY`, `GROUP BY`, `HAVING`
- [ ] `JOIN` (INNER, LEFT, RIGHT, FULL)
- [ ] Subconsultas
- [ ] Índices
- [ ] Funciones de agregación (`COUNT`, `SUM`, `AVG`, `MAX`, `MIN`)

### PostgreSQL
- [ ] Instalación y configuración (local o Docker)
- [ ] Crear bases de datos y tablas
- [ ] Tipos de datos comunes
- [ ] pgAdmin o DBeaver como cliente

### JPA / Hibernate
- [ ] ¿Qué es ORM? ¿Qué es JPA vs Hibernate?
- [ ] `@Entity` y `@Table`
- [ ] `@Id` y `@GeneratedValue` (estrategias: IDENTITY, SEQUENCE, UUID)
- [ ] `@Column` — Personalización de columnas
- [ ] Relaciones:
  - [ ] `@OneToOne`
  - [ ] `@OneToMany` / `@ManyToOne`
  - [ ] `@ManyToMany`
  - [ ] `@JoinColumn` y `@JoinTable`
- [ ] Fetch types: `LAZY` vs `EAGER`
- [ ] Cascade types
- [ ] `@Embeddable` y `@Embedded`
- [ ] Enums con JPA (`@Enumerated`)
- [ ] Auditoría: `@CreatedDate`, `@LastModifiedDate`

### Spring Data JPA
- [ ] `JpaRepository<T, ID>` — CRUD automático
- [ ] Query Methods por convención (`findByName`, `findByEmailAndStatus`)
- [ ] `@Query` con JPQL
- [ ] `@Query` con SQL nativo (`nativeQuery = true`)
- [ ] Paginación con `Pageable` y `Page<T>`
- [ ] Ordenamiento con `Sort`
- [ ] Projections (interfaces y clases)
- [ ] Specifications para queries dinámicas

### Migraciones
- [ ] **Flyway** — Migraciones versionadas (recomendado)
- [ ] **Liquibase** — Alternativa (conocimiento básico)
- [ ] Buenas prácticas en migraciones

### Transacciones
- [ ] `@Transactional` — Cómo y cuándo usarlo
- [ ] Propagation types
- [ ] Rollback y excepciones

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Spring Data JPA Reference](https://docs.spring.io/spring-data/jpa/docs/current/reference/html/)
- [Baeldung — JPA](https://www.baeldung.com/learn-jpa-hibernate)
- [Vlad Mihalcea Blog](https://vladmihalcea.com/) — Experto en Hibernate
