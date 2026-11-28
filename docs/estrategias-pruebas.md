# Estrategia de pruebas

## Backend
* JUnit 5: pruebas unitarias (RN-01, RN-02) y camino básico (RN-03, RN-04).
* Mockito: PrestamoService con repositorios simulados.
* MockMvc (@WebMvcTest): controlador de libros.
* @SpringBootTest: flujo completo con H2 y datos-prueba.sql.
* JaCoCo: cobertura mínima de 80 %.

## Frontend
* Vitest + TestBed: pantallas /libros y /prestamos.
* HttpTestingController: LibroService y Prestamo.
* Cypress: flujos E2E 1, 2 y 3.

## API
* Postman/Newman: postman/coleccion.json (8 requests).
