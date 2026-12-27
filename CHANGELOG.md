# Historial de cambios

## Sin publicar

### 2026-11-10

- Preparada la documentación inicial de PartePro.
- Definido el primer recorrido online y las fases posteriores de presupuestos y offline.
- Añadidas pautas de arquitectura, Git, calidad, seguridad y continuidad entre agentes.

- F1.1: entorno comprobado y versiones fijadas (Java 25 LTS, Spring Boot 4.1.2, Node 24, Docker 29).
- Flujo de Git documentado: terminal, PR con varios commits, merge con mensaje propio y sin coautoría de agentes de IA.

### 2026-11-11

- F1.2 (parte automática): proyecto frontend con Vue 3, TypeScript, Vue Router, Pinia, ESLint, Oxlint y Prettier generado con create-vue; lockfile versionado.
- Registro de skills de Claude y reparto de trabajo con Codex en docs/herramientas.md.
- Retirado el contenido de demo de create-vue.

### 2026-11-23

- F1.2 terminada: marco propio de la app con router de una ruta, cabecera semántica, vista de inicio provisional y estilos base mobile first con foco visible.
- Página en español con título PartePro.
- Plugins de Claude seleccionados por fase: `.claude/settings.json` desactiva en este repositorio los que no encajan, y docs/herramientas.md lista activos, en espera y descartados.
- Normas de Git: commits agrupados por paso y descripción propia en cada PR.

### 2026-11-24

- F1.3 terminada: proyecto backend con Spring Boot 4.1.3, Java 25 y Maven Wrapper, y endpoint `GET /api/health` con su prueba de la capa web.
- Spring Boot 4.1.3 en lugar de 4.1.2, que Spring Initializr ya no ofrece (ADR-009 ajustado).

### 2026-12-17

- F1.4 terminada: PostgreSQL 18.7 con Docker Compose, Flyway y configuración del backend por variables de entorno (`.env.example`).
- Migración V1 con la tabla `usuario` (UUID, rol validado, versión optimista, fechas en UTC, email único sin distinguir mayúsculas).
- Entidad `Usuario`, `Rol` y `UsuarioRepository`, con pruebas de integración contra PostgreSQL real en Testcontainers.

### 2026-12-20

- F1.5 terminada: Dockerfiles multi-etapa del backend (JDK para compilar, JRE y usuario sin privilegios para ejecutar) y del frontend (Node para compilar, nginx para servir).
- nginx sirve la web, devuelve `index.html` en las rutas del router y reenvía `/api/` a la API: un solo origen, sin CORS.
- `compose.yaml` levanta `db`, `api` y `web` (solo `web` y `db` publican puerto, ambos en 127.0.0.1).

### 2026-12-27

- F1.6 (parcial): Vitest y primera prueba del frontend (`HomeView`), workflow de CI para frontend y backend, y Mockito configurado como agente. Sonar pendiente.

Hay el frontend base, un endpoint de salud y la tabla de usuarios; todavía no hay funcionalidad de producto visible.
