-- Datos controlados para las pruebas de integración.
-- Sin ids fijos: la identidad asigna 1, 2... y no choca con nuevos INSERT (H4).

INSERT INTO estudiantes (dni, nombre, estado) VALUES
    ('70000001', 'Juan Perez', 'ACTIVO'),
    ('70000002', 'Carlos Mamani', 'INACTIVO');

INSERT INTO libros (isbn, titulo, autor, ejemplares_disponibles) VALUES
    ('978-0000000001', 'Programacion Java', 'Deitel', 3),
    ('978-0000000002', 'Bases de Datos', 'Date', 0);

INSERT INTO prestamos (estado, fecha_prestamo, estudiante_id, libro_id) VALUES
    ('ACTIVO', '2026-09-17', 1, 1),
    ('DEVUELTO', '2026-09-10', 1, 1);
