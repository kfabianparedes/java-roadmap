# Introducción a Spring Boot 3

## 📖 ¿Qué es?
Spring Boot es el framework más utilizado en la industria Java para construir aplicaciones backend. Simplifica la configuración de Spring Framework, permitiendo crear aplicaciones listas para producción de forma rápida.

## 🔑 Conceptos Clave

### Spring Framework vs Spring Boot
- [ ] ¿Qué es Spring Framework? — IoC Container, DI
- [ ] ¿Qué es Spring Boot? — Auto-configuration, starters, embedded server
- [ ] ¿Por qué Spring Boot 3? — Requiere Java 17+, Jakarta EE 9+

### Primeros Pasos
- [ ] **Spring Initializr** (`start.spring.io`) — Crear un proyecto
- [ ] Estructura de un proyecto Spring Boot
- [ ] El archivo `pom.xml` — Dependencias y starters
- [ ] `@SpringBootApplication` — Punto de entrada
- [ ] Embedded Tomcat — Servidor web incluido

### Inyección de Dependencias (DI)
- [ ] ¿Qué es la inversión de control (IoC)?
- [ ] `@Component`, `@Service`, `@Repository`, `@Controller`
- [ ] `@Autowired` — Inyección por constructor (recomendado)
- [ ] `@Bean` y `@Configuration`
- [ ] Scopes: `singleton`, `prototype`, `request`, `session`
- [ ] `@Qualifier` para resolver ambigüedad

### Configuración
- [ ] `application.properties` vs `application.yml`
- [ ] `@Value` para inyectar propiedades
- [ ] `@ConfigurationProperties` para configuración tipada
- [ ] Perfiles (`spring.profiles.active`) — `dev`, `test`, `prod`
- [ ] Variables de entorno y prioridad de configuración

### Ciclo de vida
- [ ] `@PostConstruct` y `@PreDestroy`
- [ ] `ApplicationRunner` y `CommandLineRunner`
- [ ] Actuator — Monitoreo y health checks

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Spring Boot Reference Documentation](https://docs.spring.io/spring-boot/docs/current/reference/htmlsingle/)
- [Spring Guides](https://spring.io/guides)
- [Baeldung — Spring Boot](https://www.baeldung.com/spring-boot)
