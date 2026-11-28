# BiblioTech v2

Backend Spring Boot 4 (Java 21) · Frontend Angular 22 · PostgreSQL 17 · Docker · GitHub Actions · Render

## Levantar todo con Docker
```bash
cp .env.example .env            # y cambia POSTGRES_PASSWORD
docker compose up -d --build
docker compose ps               # db, backend y frontend en "running"
```
Frontend: http://localhost:4200 · API: http://localhost:8080/api/libros

## Desarrollo local (sin Docker para backend/frontend)
```bash
docker compose up -d db
cd backend  && ./mvnw spring-boot:run     # perfil dev, lee ../.env
cd frontend && npm install && npm start   # proxy /api -> :8080
```

## Pipeline
| Workflow | Cuándo | Qué hace |
| --- | --- | --- |
| `ci.yml` | push y PR | `mvn verify` + JaCoCo, SonarCloud, lint, `ng test`, build, imágenes Docker |
| `cd.yml` | merge a `main` / manual | Publica imágenes `X.Y.Z` en ghcr.io, crea tag `vX.Y.Z` y despliega en Render |
| `seguridad.yml` | cambios en `pom.xml` / manual | Escaneo de dependencias con Trivy |

Versión actual: ver `VERSION`. Ramas y revisión: `docs/politica-ramas.md`. Entrega y rollback: `docs/estrategia-entrega.md`. Rendimiento: `performance/README.md`.

## Perfiles de Spring
- `dev`: PostgreSQL local, variables desde `.env`.
- `prod`: `DB_URL`, `DB_USER`, `DB_PASSWORD` por variables de entorno (Render). Sin secretos en el repositorio.

## Comandos de revisión
| Comando | Qué comprueba |
| --- | --- |
| `git log --graph --oneline --all` | Flujo de ramas |
| Pestaña **Actions** | Historial del pipeline |
| `docker compose up -d --build` y `docker compose ps` | Los 3 contenedores activos |
| `docker pull ghcr.io/walter150924/bibliotech-backend:1.0.0` | Imagen publicada con versión |
| URL pública | Sistema con HTTPS |
