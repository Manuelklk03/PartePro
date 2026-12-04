<h1 align="center">PartePro</h1>
<p align="center"><strong>Gestión de avisos e intervenciones para técnicos a domicilio</strong></p>

![CI Pendiente](https://img.shields.io/badge/CI-Pendiente-666666?style=flat-square)
![Licencia Sin especificar](https://img.shields.io/badge/Licencia-Sin%20especificar-666666?style=flat-square)
![Vue 3.5](https://img.shields.io/badge/Vue-3.5-42B883?style=flat-square&logo=vuedotjs)
![TypeScript 6.0](https://img.shields.io/badge/TypeScript-6.0-3178C6?style=flat-square&logo=typescript)
![Vite 8.2](https://img.shields.io/badge/Vite-8.2-646CFF?style=flat-square&logo=vite)
![Docker Previsto](https://img.shields.io/badge/Docker-Previsto-666666?style=flat-square&logo=docker)

## El producto

PartePro reúne el trabajo que empieza con una llamada del cliente y termina con el parte de una visita.

| Paso | Qué hará el equipo |
| --- | --- |
| Aviso | Registrar al cliente y anotar qué necesita. |
| Visita | Asignar un técnico y acordar cuándo irá. |
| Intervención | Registrar desde el móvil el trabajo realizado. |
| Cierre | Consultar el historial y entregar el parte al cliente. |

## Estado y rumbo

La base del frontend ya tiene una cabecera, el router y una pantalla inicial provisional. El flujo de avisos sigue pendiente de implementar y de validar con técnicos. La PR de F1.2 documenta la retirada de la demo de Vue y la comprobación de lint, tipos y build. [PR #4](../../pull/4)

F1.3 prepara la API y su endpoint de salud con **Java 25**, **Spring Boot 4.1.2** y Maven Wrapper. PostgreSQL, CI, Docker, PDF, presupuestos y uso sin conexión forman parte de fases posteriores. [Estado actual](docs/STATUS.md) · [Roadmap](docs/roadmap.md)

## Probar la base

Desde la raíz, en PowerShell:

```powershell
Set-Location frontend
npm.cmd ci
npm.cmd run dev
```

[Producto](docs/producto.md) · [Arquitectura](docs/arquitectura.md) · [Decisiones](docs/decisiones/README.md)
