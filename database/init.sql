-- BIBLIOTECH V2: tablas y datos iniciales.
-- Las tablas se crean aquí porque Postgres ejecuta este script
-- antes de que arranque el backend (H5).

CREATE TABLE IF NOT EXISTS estudiantes (
    id     BIGSERIAL PRIMARY KEY,
    dni    VARCHAR(255) NOT NULL UNIQUE,
    nombre VARCHAR(255),
    estado VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS libros (
    id                     BIGSERIAL PRIMARY KEY,
    isbn                   VARCHAR(255) NOT NULL UNIQUE,
    titulo                 VARCHAR(255),
    autor                  VARCHAR(255),
    ejemplares_disponibles INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS prestamos (
    id             BIGSERIAL PRIMARY KEY,
    fecha_prestamo DATE,
    estado         VARCHAR(255),
    estudiante_id  BIGINT REFERENCES estudiantes(id),
    libro_id       BIGINT REFERENCES libros(id)
);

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
