# Docker y Contenedores

## 📖 ¿Qué es?
Docker permite empaquetar aplicaciones con todas sus dependencias en contenedores portables. Es estándar en banca y fintech para garantizar que la aplicación funciona igual en desarrollo, testing y producción.

## 🔑 Conceptos Clave

### Fundamentos de Docker
- [ ] ¿Qué es un contenedor vs máquina virtual?
- [ ] ¿Qué es una imagen Docker?
- [ ] Docker Engine, Docker CLI, Docker Desktop
- [ ] Docker Hub — Registro de imágenes

### Dockerfile
- [ ] `FROM` — Imagen base
- [ ] `COPY` y `ADD` — Copiar archivos
- [ ] `RUN` — Ejecutar comandos
- [ ] `CMD` vs `ENTRYPOINT`
- [ ] `EXPOSE` — Declarar puertos
- [ ] `ENV` — Variables de entorno
- [ ] `WORKDIR` — Directorio de trabajo
- [ ] `.dockerignore`
- [ ] Multi-stage builds — Optimizar tamaño de imagen

### Dockerfile para Spring Boot
- [ ] Imagen base: `eclipse-temurin:17-jre`
- [ ] Copiar el JAR generado
- [ ] Configurar con variables de entorno
- [ ] Ejemplo completo optimizado

### Docker Compose
- [ ] `docker-compose.yml` — Definir múltiples servicios
- [ ] Servicio de la aplicación Spring Boot
- [ ] Servicio de PostgreSQL
- [ ] Servicio de Redis (opcional)
- [ ] `volumes` — Persistencia de datos
- [ ] `networks` — Comunicación entre contenedores
- [ ] `depends_on` — Orden de inicio
- [ ] Variables de entorno con `.env`

### Comandos Esenciales
- [ ] `docker build`, `docker run`, `docker stop`
- [ ] `docker ps`, `docker logs`, `docker exec`
- [ ] `docker-compose up`, `docker-compose down`
- [ ] `docker images`, `docker rmi`, `docker system prune`

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Docker Documentation](https://docs.docker.com/)
- [Docker Hub](https://hub.docker.com/)
- [Spring Boot Docker Guide](https://spring.io/guides/topicals/spring-boot-docker/)
- [Baeldung — Docker with Spring Boot](https://www.baeldung.com/dockerizing-spring-boot-application)
