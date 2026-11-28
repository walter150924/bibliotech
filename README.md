# BiblioTech v2

## Entorno
Java 21 · Maven · Node.js 22/24 · Angular CLI 22 · Docker Desktop · Newman

## Levantar la aplicación
```bash
docker compose up -d db                      # PostgreSQL 17 en el puerto 5432
cd backend  && mvn spring-boot:run           # http://localhost:8080
cd frontend && npm install && npm start      # http://localhost:4200
```
Si ya habías levantado la base antes, recréala para cargar las tablas nuevas:
`docker compose down -v && docker compose up -d db`

## Comandos de revisión
| Comando | Dónde | Qué comprueba |
| --- | --- | --- |
| `mvn test` | backend | 18 pruebas unitarias, camino básico y Mockito |
| `mvn verify` | backend | 7 pruebas de controlador e integración + JaCoCo ≥ 80 % |
| `ng test --watch=false --code-coverage` | frontend | 9 pruebas Angular |
| `npx cypress run` | frontend (app levantada) | 3 flujos E2E |
| `newman run postman/coleccion.json` | raíz (backend levantado) | 8 requests de la API |

Reporte JaCoCo: `backend/target/site/jacoco/index.html`
