INSERT INTO estudiantes (dni, nombre, estado) VALUES
    ('70000001', 'Juan Perez', 'ACTIVO'),
    ('70000002', 'Maria Quispe', 'ACTIVO'),
    ('70000003', 'Carlos Mamani', 'INACTIVO')
ON CONFLICT (dni) DO NOTHING;

INSERT INTO libros (isbn, titulo, autor, ejemplares_disponibles) VALUES
    ('978-0000000001', 'Programacion en Java', 'James Gosling', 5),
    ('978-0000000002', 'Desarrollo Web con Angular', 'Equipo Angular', 3),
    ('978-0000000003', 'Bases de Datos', 'Autor de prueba', 0)
ON CONFLICT (isbn) DO NOTHING;
