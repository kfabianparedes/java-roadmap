# APIs REST con Spring Boot

## 📖 ¿Qué es?
Las APIs REST (Representational State Transfer) son el estándar de comunicación entre servicios. Spring Boot facilita la creación de APIs REST robustas, documentadas y listas para producción.

## 🔑 Conceptos Clave

### Fundamentos REST
- [ ] ¿Qué es REST? Principios y restricciones
- [ ] Métodos HTTP: `GET`, `POST`, `PUT`, `PATCH`, `DELETE`
- [ ] Códigos de estado HTTP: `2xx`, `3xx`, `4xx`, `5xx`
- [ ] Diseño de URLs RESTful (buenas prácticas)

### Controllers
- [ ] `@RestController` vs `@Controller`
- [ ] `@RequestMapping` — Mapeo base de rutas
- [ ] `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`, `@PatchMapping`
- [ ] `@PathVariable` — Parámetros en la URL
- [ ] `@RequestParam` — Query parameters
- [ ] `@RequestBody` — Body de la petición (JSON)
- [ ] `@ResponseBody` — Respuesta como JSON

### Respuestas
- [ ] `ResponseEntity<T>` — Control total de la respuesta
- [ ] Códigos de estado personalizados
- [ ] Headers personalizados

### DTOs y Mapeo
- [ ] ¿Qué es un DTO y por qué usarlo?
- [ ] Separación Entity ↔ DTO
- [ ] Mapeo manual vs **MapStruct** vs ModelMapper
- [ ] Record como DTO (Java 17)

### Validaciones
- [ ] Bean Validation con `@Valid`
- [ ] `@NotNull`, `@NotBlank`, `@Size`, `@Email`, `@Min`, `@Max`
- [ ] `@Pattern` para regex
- [ ] Validaciones personalizadas
- [ ] Mensajes de error personalizados

### Manejo de Errores
- [ ] `@ControllerAdvice` — Manejador global de excepciones
- [ ] `@ExceptionHandler` — Manejar excepciones específicas
- [ ] Respuestas de error estandarizadas (Problem Details - RFC 7807)
- [ ] Excepciones de negocio personalizadas

### Documentación
- [ ] **SpringDoc OpenAPI 3** (reemplazo de Swagger)
- [ ] `@Operation`, `@ApiResponse`, `@Schema`
- [ ] Swagger UI — Interfaz interactiva
- [ ] Exportar especificación OpenAPI

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Spring MVC — Building REST Services](https://spring.io/guides/tutorials/rest/)
- [Baeldung — REST with Spring](https://www.baeldung.com/rest-with-spring-series)
- [SpringDoc OpenAPI](https://springdoc.org/)
