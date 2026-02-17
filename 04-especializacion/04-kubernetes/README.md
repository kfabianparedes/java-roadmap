# Kubernetes

## 📖 ¿Qué es?
Kubernetes (K8s) es la plataforma de orquestación de contenedores estándar de la industria. Automatiza el despliegue, escalado y gestión de aplicaciones containerizadas. Lo usan bancos, fintechs y startups por igual.

## 🔑 Conceptos Clave

### Fundamentos
- [ ] ¿Qué es Kubernetes y por qué usarlo?
- [ ] Docker vs Kubernetes — Complementarios, no competidores
- [ ] Arquitectura: Control Plane, Worker Nodes
- [ ] Cluster local con Minikube o Docker Desktop

### Objetos principales
- [ ] **Pod** — Unidad mínima de despliegue
- [ ] **Deployment** — Gestión de réplicas y actualizaciones
- [ ] **Service** — Exponer pods (ClusterIP, NodePort, LoadBalancer)
- [ ] **ConfigMap** — Configuración externa
- [ ] **Secret** — Datos sensibles
- [ ] **Namespace** — Aislamiento lógico
- [ ] **Ingress** — Enrutamiento HTTP externo

### Manifiestos YAML
- [ ] Estructura básica de un manifiesto
- [ ] Labels y Selectors
- [ ] Deployment YAML para Spring Boot
- [ ] Service YAML
- [ ] ConfigMap y Secret YAML
- [ ] Ingress YAML

### kubectl
- [ ] `kubectl apply`, `kubectl get`, `kubectl describe`
- [ ] `kubectl logs`, `kubectl exec`
- [ ] `kubectl port-forward`
- [ ] `kubectl scale`
- [ ] `kubectl rollout` (actualizaciones y rollbacks)

### Helm (básico)
- [ ] ¿Qué es Helm? — Gestor de paquetes para K8s
- [ ] Charts, Values, Templates
- [ ] `helm install`, `helm upgrade`, `helm list`

### Despliegue de Spring Boot en K8s
- [ ] Crear imagen Docker
- [ ] Crear manifiesto Deployment + Service
- [ ] ConfigMaps para `application.yml`
- [ ] Secrets para credenciales
- [ ] Health checks: liveness y readiness probes
- [ ] Resource limits (CPU, memoria)

## 💻 Ejemplos de Código

*Agregar ejemplos a medida que avances...*

## ✏️ Ejercicios

*Agregar ejercicios resueltos...*

## 📌 Notas Personales

*Agregar notas, dudas resueltas, tips...*

## 🔗 Referencias

- [Kubernetes Documentation](https://kubernetes.io/docs/)
- [Kubernetes by Example](https://kubyexample.com/)
- [Spring Boot on Kubernetes Guide](https://spring.io/guides/topicals/spring-boot-kubernetes/)
