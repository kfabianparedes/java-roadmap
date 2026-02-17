# Testing en Java y Spring Boot

## 📖 ¿Qué es?
El testing es una parte fundamental del desarrollo profesional. En el sector financiero es **obligatorio** tener alta cobertura de tests. JUnit 5 y Mockito son las herramientas estándar.

## 🔑 Conceptos Clave

### Tipos de Tests
- [ ] **Unit Tests** — Prueban una unidad aislada (clase/método)
- [ ] **Integration Tests** — Prueban la interacción entre componentes
- [ ] **End-to-End Tests** — Prueban el flujo completo

### JUnit 5
- [ ] `@Test` — Marcar un método como test
- [ ] `@DisplayName` — Nombre descriptivo del test
- [ ] `@BeforeEach` / `@AfterEach` — Setup y teardown por test
- [ ] `@BeforeAll` / `@AfterAll` — Setup y teardown global
- [ ] `@Disabled` — Deshabilitar un test
- [ ] `@Nested` — Agrupar tests por contexto
- [ ] `@ParameterizedTest` — Tests con múltiples datos
- [ ] `@ValueSource`, `@CsvSource`, `@MethodSource`
- [ ] Assertions:
  - [ ] `assertEquals`, `assertNotEquals`
  - [ ] `assertTrue`, `assertFalse`
  - [ ] `assertNull`, `assertNotNull`
  - [ ] `assertThrows`
  - [ ] `assertAll` — Múltiples assertions
  - [ ] `assertTimeout`

### Mockito
- [ ] ¿Qué es mocking y por qué usarlo?
- [ ] `@Mock` — Crear un mock
- [ ] `@InjectMocks` — Inyectar mocks en la clase bajo test
- [ ] `@ExtendWith(MockitoExtension.class)`
- [ ] `when().thenReturn()` — Definir comportamiento
- [ ] `when().thenThrow()` — Simular excepciones
- [ ] `verify()` — Verificar que se llamó un método
- [ ] `verify(times(n))`, `verify(never())`
- [ ] `any()`, `eq()`, `anyString()` — Argument matchers
- [ ] `@Captor` y `ArgumentCaptor`
- [ ] `@Spy` — Mock parcial

### Testing en Spring Boot
- [ ] `@SpringBootTest` — Test de integración completo
- [ ] `@WebMvcTest` — Test de controllers (capa web)
- [ ] `@DataJpaTest` — Test de repositorios (capa datos)
- [ ] `MockMvc` — Simular peticiones HTTP
- [ ] `@MockBean` — Reemplazar bean por mock en contexto Spring
- [ ] **Testcontainers** — Base de datos real en Docker para tests
- [ ] Test de APIs con `TestRestTemplate` o `WebTestClient`

### Cobertura y Calidad
- [ ] **JaCoCo** — Reportes de cobertura de código
- [ ] Configuración de cobertura mínima
- [ ] Qué cubrir vs qué NO cubrir
- [ ] TDD (Test-Driven Development) — Concepto y práctica

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/)
- [Baeldung — Testing in Spring Boot](https://www.baeldung.com/spring-boot-testing)
- [Testcontainers](https://www.testcontainers.org/)
