# PartePro

![PartePro: aviso, visita, intervención y parte](docs/assets/readme/hero.svg)

![Estado-base frontend](https://img.shields.io/badge/Estado-base_frontend-241A12?style=for-the-badge) ![Vue 3](https://img.shields.io/badge/Vue_3-4FC08D?style=for-the-badge&logo=vuedotjs&logoColor=white) ![TypeScript](https://img.shields.io/badge/TypeScript-3178C6?style=for-the-badge&logo=typescript&logoColor=white) ![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white) ![Spring Boot previsto](https://img.shields.io/badge/Spring_Boot_previsto-6DB33F?style=for-the-badge&logo=springboot&logoColor=white) ![PostgreSQL previsto](https://img.shields.io/badge/PostgreSQL_previsto-4169E1?style=for-the-badge&logo=postgresql&logoColor=white) ![Sin demo](https://img.shields.io/badge/Sin_demo-555555?style=for-the-badge)

Gestión de avisos e intervenciones para técnicos a domicilio.

PartePro permitirá recibir un aviso, asignarlo a un técnico, registrar el trabajo y entregar un parte al cliente. Después incorporará presupuestos con versiones y captura de notas y fotos sin conexión.

**Estado: base frontend existente; backend, demo y validación con usuarios pendientes.**
Ya existe una base de frontend en Vue 3 y TypeScript sobre la que construir el recorrido. El backend, la persistencia completa, la demo pública y la validación con negocios reales todavía no están cerrados, así que las funciones descritas deben leerse como alcance previsto, salvo la base frontend ya creada.

## Recorrido previsto

1. El responsable crea un cliente y un aviso.
2. Asigna un técnico y una visita.
3. El técnico registra el trabajo desde el móvil.
4. El responsable cierra el aviso y consulta su historial.
5. En fases posteriores: presupuesto, aceptación del cliente, PDF y sincronización.

El primer ámbito de trabajo será un pequeño negocio con técnicos a domicilio. No se presupone que Cerrajería NOA vaya a utilizarlo. La validación con usuarios está pendiente y debe confirmar el recorrido antes de dar por cerrado el alcance.

| Momento | Quién actúa | Resultado |
| --- | --- | --- |
| **Aviso** | Responsable | Cliente, problema y datos de contacto registrados |
| **Visita** | Responsable | Técnico y cita asignados |
| **Intervención** | Técnico | Trabajo, notas y evidencias registrados |
| **Parte** | Responsable / cliente | Cierre e historial consultable |

## Stack elegido para el plan

| Parte | Elección |
| --- | --- |
| Frontend *(base existente)* | Vue 3, TypeScript estricto, Vite, Vue Router, Pinia |
| Backend *(previsto)* | Java, Spring Boot, Spring Security, Spring Data JPA, Maven Wrapper |
| Datos | PostgreSQL, Flyway |
| Sesión | Cookie HttpOnly y protección CSRF |
| Calidad | ESLint, Prettier, comprobación de tipos, análisis Java |
| Pruebas | Vitest, Vue Test Utils, JUnit, pruebas de integración y Playwright |
| Entorno y entrega | Docker Compose, GitHub Actions, SonarQube Cloud |
| Offline, en fase posterior | Service worker, IndexedDB y cola de operaciones |

La base frontend ya existe; las versiones exactas del backend y sus dependencias se verificarán y fijarán al implementarlo. Todavía no hay demo pública ni un despliegue completo del recorrido.

## Documentación

- [Empezar](00-EMPEZAR.md)
- [Pautas para agentes](AGENTS.md)
- [Estado actual](docs/STATUS.md)
- [Producto y alcance](docs/producto.md)
- [Arquitectura](docs/arquitectura.md)
- [Modelo y reglas](docs/dominio.md)
- [Fases](docs/roadmap.md)
- [Flujo de Git](docs/git-workflow.md)
- [Calidad y entrega](docs/calidad-devops.md)
- [Seguridad](docs/seguridad.md)
- [Sincronización](docs/offline.md)
- [Diseño](docs/diseno.md)
- [Validación del producto](docs/validacion.md)
- [Decisiones](docs/decisiones/README.md)
- [Continuar con una IA](docs/CONTINUAR-CON-IA.md)
- [Fuentes técnicas](docs/fuentes.md)
- [Cambios](CHANGELOG.md)

## Autor

Manuel Casinos Pérez · [GitHub](https://github.com/Manuelklk03) · [Portfolio](https://manuelcasinos.es/)

Licencia: pendiente de elección antes de distribuir la aplicación como software reutilizable.
