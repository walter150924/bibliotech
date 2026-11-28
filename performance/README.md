# Pruebas de rendimiento (JMeter)

Plan: `bibliotech.jmx`
- **Consulta del catálogo:** 50 usuarios, `GET /api/libros`, 10 veces cada uno. Espera 200.
- **Registro de préstamos:** 20 usuarios, `POST /api/prestamos`, 10 veces cada uno. Acepta 200 (registrado) o 400 (rechazado por RN-03), porque ambos son respuestas correctas.

## Ejecutar (modo consola)
```bash
# Local (backend en http://localhost:8080)
jmeter -n -t performance/bibliotech.jmx -l performance/resultados.jtl -e -o performance/reporte

# Contra la URL pública
jmeter -n -t performance/bibliotech.jmx -Jprotocolo=https -Jhost=TU-FRONTEND.onrender.com -Jpuerto=443 \
       -l performance/resultados.jtl -e -o performance/reporte
```
Abre `performance/reporte/index.html`: usuarios concurrentes, tiempo de respuesta (promedio, p90, p95) y % de error.
