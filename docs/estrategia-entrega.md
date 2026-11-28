# Estrategia de entrega: blue-green

**Elegida:** blue-green.

**Por qué:** BiblioTech corre en una sola instancia por servicio en Render. Render levanta la versión nueva (green) junto a la actual (blue), espera a que `/actuator/health` responda y recién entonces cambia el tráfico. No hay caída y siempre hay una versión estable lista. Rolling no aporta con una sola instancia, y canary exige repartir tráfico por porcentaje, algo que el plan gratuito no ofrece.

**Cómo se despliega:** merge a `main` → `cd.yml` publica `bibliotech-backend:X.Y.Z` y `bibliotech-frontend:X.Y.Z` en ghcr.io → llama a los deploy hooks de Render con esa imagen.

**Rollback:**
1. GitHub → Actions → **BiblioTech CD** → **Run workflow** → escribir la versión anterior (ej. `1.0.0`).
2. El workflow vuelve a desplegar esa imagen, que ya está publicada y no se reconstruye.
3. Alternativa manual: en Render, botón **Rollback** del deploy anterior.
