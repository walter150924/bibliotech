# BiblioTech con Docker y Docker Compose

Despliegue local de BiblioTech en tres contenedores: base de datos, backend y frontend.

**Repositorio:** https://github.com/walter150924/bibliotech
**Autor:** Walter Geronimo Cayte Sejje

## 1. Requisitos previos

- Docker Desktop instalado y en estado *running* (`docker --version`, `docker compose version`).
- Git para clonar el repositorio.
- No hace falta instalar Java, Node.js ni PostgreSQL: vienen dentro de las imágenes.

## 2. Estructura de contenedores

```
Navegador (localhost:4200)
        │
        ▼
 frontend  (Angular + Nginx, puerto 80 → 4200)
        │  /api/  → proxy_pass http://backend:8080
        ▼
 backend   (Spring Boot, Java 21, puerto 8080)
        │  jdbc:postgresql://db:5432/bibliotech_db
        ▼
 db        (PostgreSQL 17, puerto 5432 → 15432)  ── volumen postgres_data
```

| Servicio | Imagen | Puerto publicado | Función |
|---|---|---|---|
| `db` | `postgres:17` | 15432 → 5432 | Guarda libros, estudiantes y préstamos; datos en el volumen `postgres_data` |
| `backend` | `bibliotech-backend:local` (build `./backend`) | 8080 → 8080 | API REST `/api/libros`, `/api/estudiantes`, `/api/prestamos` |
| `frontend` | `bibliotech-frontend:local` (build `./frontend`) | 4200 → 80 | Sirve Angular y reenvía `/api/` al backend |

Entre contenedores se usa el **nombre del servicio** (`db`, `backend`); desde el navegador se usa `localhost` y el puerto publicado.

Archivos de contenerización:

```
bibliotech/
├── backend/
│   ├── Dockerfile        (multi-stage: JDK 21 compila, JRE 21 ejecuta)
│   └── .dockerignore     (target/ .idea/ .git/ *.iml)
├── frontend/
│   ├── Dockerfile        (multi-stage: Node 22 compila, Nginx sirve)
│   ├── nginx.conf        (rutas de Angular y proxy /api/)
│   └── .dockerignore     (node_modules/ dist/ .angular/ .git/)
├── docker-compose.yml
├── .env.example          (se sube a GitHub)
└── .env                  (credenciales reales, en .gitignore)
```

## 3. Configuración

```powershell
copy .env.example .env
```

Editar `.env` y poner una contraseña propia en `POSTGRES_PASSWORD`. El archivo `.env` no se sube a GitHub.

## 4. Comandos

### Construcción y ejecución

| Comando | Función |
|---|---|
| `docker compose config` | Valida el YAML y muestra las variables ya reemplazadas |
| `docker compose up -d --build` | Construye las imágenes y levanta los 3 servicios en segundo plano |
| `docker images` | Lista las imágenes construidas |

### Inspección

| Comando | Función |
|---|---|
| `docker compose ps` | Estado de los servicios (`db` debe estar *healthy*) |
| `docker compose logs -f backend` | Registros del backend en vivo (Ctrl+C para salir) |
| `docker compose logs db` | Registros de PostgreSQL |
| `curl http://localhost:8080/api/libros` | Prueba la API desde fuera de Docker |
| `curl http://localhost:4200/api/libros` | Prueba la API pasando por Nginx |

### Detención

| Comando | Función |
|---|---|
| `docker compose stop` | Detiene los contenedores sin borrarlos |
| `docker compose down` | Detiene y elimina contenedores y red (los datos quedan en el volumen) |
| `docker compose down -v` | Lo mismo y además borra el volumen (base de datos vacía) |

Abrir **http://localhost:4200** en el navegador.

## 5. Capturas del sistema funcionando

- `docker compose ps` con los tres servicios en *Up* y `db` *healthy*.
- BiblioTech en `http://localhost:4200` mostrando datos cargados desde la API.

(Ver el informe de la sesión 9.)

## 6. Problemas encontrados y solución

| Síntoma | Causa | Solución |
|---|---|---|
| `password authentication failed` al conectar a PostgreSQL | Un PostgreSQL instalado en Windows ya usaba el 5432 | Publicar la base en el `15432` (`DB_PORT` en `.env`); el 5433 está reservado por Windows |
| `port is already allocated` en 15432 | Seguía corriendo el compose de la versión anterior | `docker compose down` en la carpeta anterior y luego `docker compose up -d --force-recreate` |
| El backend no resuelve el host `db` | Contenedores creados en redes distintas | Recrear todo con `--force-recreate` para que queden en la misma red de Compose |
| Pantalla en blanco o 404 en rutas de Angular | Nginx no devolvía `index.html` | `try_files $uri $uri/ /index.html;` en `nginx.conf` |
| `Connection refused` usando `localhost` en el backend | Dentro del contenedor, `localhost` es el propio backend | Usar `jdbc:postgresql://db:5432/...` |

## 7. Buenas prácticas aplicadas

- Versiones fijas: `postgres:17`, `eclipse-temurin:21`, `node:22-alpine`, `nginx:1.29-alpine`.
- `.dockerignore` en backend y frontend.
- Credenciales en `.env`, fuera de Git.
- Un proceso por contenedor; el backend corre con un usuario sin privilegios (`app`).
- Las pruebas corren en GitHub Actions; la imagen solo empaqueta (`-DskipTests`).
