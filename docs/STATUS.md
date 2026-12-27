# Estado actual de PartePro

Actualizado: **2026-12-27**.

## Decisión del usuario

Desarrollar PartePro, ReconcileLab y RelayLab, en ese orden.
Se comienza con PartePro. Los otros dos quedan como proyectos posteriores y separados.

## Estado comprobado

| Elemento | Estado |
| --- | --- |
| Documentación inicial | Preparada |
| Validación con técnicos | Pendiente |
| Repositorio PartePro en GitHub | Creado; main sincronizada con origin (bc60728) |
| Entorno de desarrollo (F1.1) | Comprobado; versiones en docs/herramientas.md |
| Frontend | F1.2 terminada: marco de la app (router, cabecera, vista de inicio provisional y estilos base) sobre create-vue. `oxlint`, `eslint`, `vue-tsc`, `vite build` y `prettier --check` correctos. Sin pruebas todavía (F1.6) |
| Backend | F1.3 terminada: Spring Boot 4.1.3 con Maven Wrapper (Java 25, Web y Validation) y `GET /api/health`. `mvnw verify` correcto con 1 prueba; comprobado con el `.jar` real (HTTP 200 y `{"status":"UP"}`). Sin base de datos todavía |
| Base de datos y migraciones | F1.4 terminada: PostgreSQL 18.7 en `compose.yaml`, Flyway con la migración V1 (tabla `usuario`) y entidad `Usuario` con `UsuarioRepository` |
| Pruebas de aplicación | Backend: 6 pruebas correctas (salud, migración V1 y repositorio de usuarios, estas con PostgreSQL real en Testcontainers). Frontend: ninguna todavía |
| Docker, CI, SonarQube y CD | F1.5 terminada: Compose con `db`, `api` y `web` (imágenes multi-etapa; nginx con proxy `/api`). CI escrito (`ci.yml`), sin ejecutar aún en GitHub; SonarQube y CD pendientes |
| Demo y hosting | No configurados |
| Plugins de desarrollo | Seleccionados por fase (docs/herramientas.md); `.claude/settings.json` desactiva el resto |

## Tarea activa

**F1.6: pruebas iniciales útiles, pipeline y análisis Sonar** (después F1.7).
Modo de trabajo acordado: guiado. Manuel escribe el código (Java y Vue, no configuración) y la IA le guía; la IA hace configuraciones, Dockerfiles, CI, dependencias, documentación, comandos y Git. Las guías para Manuel explican archivos de código, sin comandos de terminal.

## Próximo resultado esperado

F1.6: pipeline de GitHub Actions con lint, tipos, pruebas y build, análisis Sonar, Mockito como agente y primera prueba útil del frontend (Vitest). Después F1.7 (documentar dependencias y configuración). Al llegar a F1.6 hay que activar los plugins cicd-automation, unit-testing, tdd-workflows y dependency-management (ver docs/herramientas.md).
Siguiente código de Manuel: la primera prueba del frontend (F1.6) y después F2 (bootstrap del responsable y usuarios técnicos), que parte de la entidad `Usuario` ya existente.

Para trabajar en otro equipo: copiar `.env.example` a `.env` y cambiar las dos claves (la misma en `POSTGRES_PASSWORD` y `DB_PASSWORD`); `docker compose up -d --build --wait` en la raíz (web en `http://localhost:8080`). Para ejecutar solo la base de datos y Spring desde el IDE: `docker compose up -d --wait db` y `.mvnw.cmd spring-boot:run` en `backend/`. Si se cambia la clave después de crear el volumen, hay que borrarlo con `docker compose down -v`, lo que elimina los datos locales.
En Windows, `docker compose build` puede fallar con `additional privileges requested: pass "--allow=fs.read=backend\\Dockerfile"`; se evita con la variable de entorno `BUILDX_BAKE_ENTITLEMENTS_FS=0`.

## Registro de sesión

Fecha: 2026-11-10
Rama y commit: feat/base-tecnica, partiendo de bc60728.
Objetivo: F1.1, comprobar el entorno y fijar versiones.
Cambios verificados: instalado Temurin 25.0.5 LTS con winget (JAVA_HOME configurado); Docker Desktop arrancado y `docker run hello-world` correcto; extensiones de VS Code para Vue, Java y Spring Boot instaladas; versiones registradas en docs/herramientas.md y ADR-009.
Comprobaciones y resultados: `git --version`, `node --version`, `npm --version`, `java -version`, `docker --version`, `docker compose version` y `gh auth status` correctos.
Limitaciones o bloqueos: ninguno. Hay que abrir Docker Desktop antes de usar `docker`. Las terminales abiertas antes de instalar Java deben reiniciarse para ver `java`.
Commits: F1.1 y normas de Git de Manuel (terminal, formato de merge, sin coautoría de IA) en la PR #1, integrada con merge commit.
Cambios sin commit: ninguno.
Siguiente tarea: F1.2 en una rama nueva desde main.
Pendientes externos: validación con técnicos; elección posterior de hosting y licencia.

Fecha: 2026-11-11
Rama y commit: feat/frontend-base, partiendo de 3d33392 (PR abierta con varios commits).
Objetivo: F1.2, parte automática (scaffold y herramientas).
Cambios verificados: skills y reparto con Codex en docs/herramientas.md; `npm create vue@latest frontend -- --ts --router --pinia --eslint --prettier`; `npm install`; package-lock.json versionado.
Comprobaciones y resultados: `npm run lint`, `npm run type-check` y `npm run build` correctos. `npm audit`: 1 aviso moderado (minimatch, dependencia transitiva de ESLint 10, solo desarrollo); el arreglo propuesto baja ESLint a 9, cambio mayor, no aplicado.
Limitaciones o bloqueos: ninguno. Sin Vitest todavía (F1.6). Contenido de demo de create-vue sin limpiar.
Cambios sin commit: ninguno tras el commit de documentación.
Siguiente tarea: parte guiada de F1.2 (limpiar demo, primera vista y store, con Manuel escribiendo el código).

Fecha: 2026-11-23
Rama y commit: feat/f1-marco-app (PR #4), partiendo de def1412.
Objetivo: cerrar F1.2 con el marco propio de la app y seleccionar los plugins por fase.
Cambios verificados: router, App.vue, HomeView.vue y main.css escritos por Manuel; index.html con lang es y título PartePro; .claude/settings.json con 102 plugins desactivados en este repositorio.
Comprobaciones y resultados: `oxlint`, `eslint`, `vue-tsc --build`, `vite build` y `prettier --check src/` correctos. Primer intento de build fallido por `var(--color border)` en App.vue (falta un guion); corregido. Ni el lint ni los tipos detectan CSS inválido; solo lo detecta el build.
Limitaciones o bloqueos: ninguno. No se ha comprobado visualmente en el navegador con `npm run dev` en esta sesión.
Cambios sin commit: ninguno.
Siguiente tarea: F1.3 (ver "Próximo resultado esperado").

Fecha: 2026-11-24
Rama y commit: feat/f1-backend-base (sin PR todavía), partiendo de d2914d3.
Objetivo: F1.3, backend con Spring Boot y endpoint de salud.
Cambios verificados: proyecto generado con Spring Initializr (Java 25, Spring Boot 4.1.3, Maven Wrapper 3.3.4 con Maven 3.10.1, Web y Validation); HealthResponse, HealthController y HealthControllerTest escritos por Manuel.
Comprobaciones y resultados: `mvnw verify` con exit 0 y 1 prueba correcta; el `.jar` arrancado responde HTTP 200 con `{"status":"UP"}` en `/api/health` y HTTP 404 en una ruta inexistente. En Spring Boot 4, `@WebMvcTest` está en `org.springframework.boot.webmvc.test.autoconfigure`. Primer intento: el test estaba en src/main en lugar de src/test y la clase vacía; corregido.
Limitaciones o bloqueos: Initializr ya no ofrecía Spring Boot 4.1.2, se usó 4.1.3 (ADR-009 ajustado). Mockito avisa de que se autoadjunta como agente en el JDK; inofensivo hoy, se trata en F1.6.
Cambios sin commit: ninguno tras el commit de documentación.
Siguiente tarea: F1.4 (ver "Próximo resultado esperado").

Fecha: 2026-12-17
Rama y commit: feat/f1-backend-base (PR que cierra F1.3 y F1.4), partiendo de d2914d3.
Objetivo: F1.4, PostgreSQL, Flyway y entidad de usuarios.
Cambios verificados: `compose.yaml` con PostgreSQL 18.7, `.env.example`, dependencias de JPA, Flyway, el driver y Testcontainers, `application.properties` por variables de entorno; `V1__crear_tabla_usuario.sql` y `MigracionesTest` de Manuel; `Rol`, `Usuario` (de Manuel) y `UsuarioRepository` con `UsuarioRepositoryTest` (Claude, a petición de Manuel).
Comprobaciones y resultados: `mvnw verify` con exit 0 y 6 pruebas correctas contra PostgreSQL 18.7 real en Testcontainers; `git diff --check` limpio.
Limitaciones o bloqueos: Docker Desktop debe estar abierto para las pruebas. Mockito avisa del autoadjunte en el JDK; se trata en F1.6. La búsqueda por email usa `upper(...)` y el índice es sobre `lower(email)`: sin problema con pocos usuarios.
Cambios sin commit: ninguno tras el commit de documentación.
Siguiente tarea: F1.5 (ver "Tarea activa").

Fecha: 2026-12-20
Rama y commit: feat/compose-completo, partiendo de 4287233 (main tras el merge #5).
Objetivo: F1.5, Compose completo reproducible.
Cambios verificados: `backend/Dockerfile` y `.dockerignore`, `frontend/Dockerfile`, `nginx.conf` y `.dockerignore`; `compose.yaml` con los servicios `api` y `web`. `.env.example` no cambia: ya contenía todas las variables que usa Compose.
Comprobaciones y resultados: las dos imágenes compilan; con `docker compose up -d --wait` y una clave de prueba, Flyway aplica la V1, `GET http://localhost:8080/api/health` devuelve HTTP 200 y `{"status":"UP"}` a través de nginx, y `/partes` devuelve 200 (fallback del router). Stack y volumen de prueba eliminados después.
Limitaciones o bloqueos: el puerto 5432 del host estaba ocupado por un contenedor de otro proyecto (`roomeet-postgres`), así que la prueba usó un override temporal sin publicar el puerto de `db`; `compose.yaml` publica 5432 fijo. `api` no tiene healthcheck: `--wait` no espera a que Spring arranque y las primeras peticiones pueden dar 502 unos segundos. En Windows, `docker compose build` necesita `BUILDX_BAKE_ENTITLEMENTS_FS=0` (ver arriba).
Cambios sin commit: los de esta tarea, antes del commit.
Siguiente tarea: F1.6 (ver "Tarea activa").

Fecha: 2026-12-27
Rama y commit: feat/f1-pruebas-ci, partiendo de aed3a7f (feat/compose-completo).
Objetivo: F1.6, pruebas iniciales, pipeline y Sonar.
Cambios verificados: Vitest, Vue Test Utils y jsdom; `HomeView.spec.ts` (escrita por Claude a petición de Manuel); `.github/workflows/ci.yml`; Mockito como agente en `pom.xml`; `npm audit fix` sin cambios incompatibles.
Comprobaciones y resultados: la prueba pasa y falla al cambiar el título a propósito; oxlint, eslint, prettier, type-check y build correctos; `mvnw -B verify` con 6 pruebas correctas.
Limitaciones o bloqueos: el CI no se ha ejecutado en GitHub (sin push). Sonar requiere que Manuel cree el proyecto en SonarQube Cloud y el secreto `SONAR_TOKEN`. Quedan 5 vulnerabilidades moderadas de npm que solo se corrigen con `--force`.
Siguiente tarea: push y PR para ver el CI, Sonar y F1.7.

## Plantilla para siguientes sesiones

Fecha:
Rama y commit:
Objetivo:
Cambios verificados:
Comprobaciones y resultados:
Limitaciones o bloqueos:
Cambios sin commit:
Siguiente tarea:
