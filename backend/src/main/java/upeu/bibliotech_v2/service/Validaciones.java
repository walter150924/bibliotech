package upeu.bibliotech_v2.service;

import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Estudiante;
import upeu.bibliotech_v2.model.Libro;

/** Validaciones de datos de RN-01 y RN-02 (sin acceso a base de datos). */
public final class Validaciones {

    private Validaciones() {
    }

    public static void validarLibro(Libro libro) {
        if (vacio(libro.getIsbn())) throw new Regla("ISBN obligatorio");
        if (vacio(libro.getTitulo())) throw new Regla("Título obligatorio");
        if (vacio(libro.getAutor())) throw new Regla("Autor obligatorio");
        if (libro.getEjemplaresDisponibles() < 0) throw new Regla("Ejemplares no pueden ser negativos");
    }

    public static void validarEstudiante(Estudiante estudiante) {
        if (vacio(estudiante.getDni())) throw new Regla("DNI obligatorio");
        if (vacio(estudiante.getNombre())) throw new Regla("Nombre obligatorio");
    }

    private static boolean vacio(String texto) {
        return texto == null || texto.isBlank();
    }
}
