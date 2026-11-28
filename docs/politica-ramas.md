# Política de ramas y revisión (Git Flow)

| Rama | Para qué | Quién escribe |
| --- | --- | --- |
| `main` | Versión en producción. Cada merge despliega (cd.yml). | Solo por PR desde `develop` |
| `develop` | Integración del equipo. | Solo por PR desde `feature/*` |
| `feature/<tema>` | Un cambio concreto (ej. `feature/ci-cache`). | Cada integrante |

## Reglas
1. Nadie hace push directo a `main` ni a `develop`: están protegidas.
2. Todo cambio entra por pull request con **1 aprobación** de un compañero.
3. El PR solo se integra si **BiblioTech CI** está en verde (pruebas, JaCoCo ≥ 80 % y quality gate de SonarCloud).
4. Se usa *Squash and merge* y se borra la rama `feature/*` al terminar.
5. Para publicar una versión: subir el número en `VERSION` y abrir PR `develop` → `main`.

## Criterios de revisión
- El cambio hace lo que dice el título del PR y nada más.
- Hay pruebas para la lógica nueva o modificada.
- No hay contraseñas, tokens ni `.env` en el código.
- Los nombres y mensajes siguen el estilo del proyecto.
- El revisor deja al menos un comentario útil o una pregunta.
