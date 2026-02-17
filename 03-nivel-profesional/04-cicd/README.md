# CI/CD — Integración y Entrega Continua

## 📖 ¿Qué es?
CI/CD automatiza la construcción, testing y despliegue de aplicaciones. En el sector financiero, los pipelines de CI/CD incluyen análisis de seguridad, calidad de código y aprobaciones obligatorias.

## 🔑 Conceptos Clave

### Fundamentos
- [ ] ¿Qué es Integración Continua (CI)?
- [ ] ¿Qué es Entrega Continua (CD)?
- [ ] ¿Qué es Despliegue Continuo?
- [ ] CI vs CD vs CD — Diferencias

### GitHub Actions
- [ ] Workflows (`.github/workflows/`)
- [ ] Triggers: `push`, `pull_request`, `schedule`
- [ ] Jobs y Steps
- [ ] Actions del marketplace
- [ ] Secrets y variables de entorno
- [ ] Pipeline básico para Spring Boot:
  - [ ] Checkout del código
  - [ ] Setup de Java 17
  - [ ] Build con Maven
  - [ ] Ejecución de tests
  - [ ] Análisis con SonarQube
  - [ ] Build de imagen Docker
  - [ ] Push a Docker Hub / ECR
- [ ] Caché de dependencias Maven
- [ ] Matrix builds (múltiples versiones)
- [ ] Artifacts y reportes

### Jenkins (conocimiento básico)
- [ ] ¿Qué es Jenkins? — Por qué lo usan los bancos
- [ ] Jenkinsfile (pipeline as code)
- [ ] Stages: Build, Test, Deploy
- [ ] Plugins comunes

### GitFlow y estrategias de branching
- [ ] GitFlow: `main`, `develop`, `feature/*`, `release/*`, `hotfix/*`
- [ ] Trunk-based development
- [ ] Conventional Commits
- [ ] Semantic Versioning

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [GitHub Actions Documentation](https://docs.github.com/en/actions)
- [Jenkins Documentation](https://www.jenkins.io/doc/)
- [Conventional Commits](https://www.conventionalcommits.org/)
