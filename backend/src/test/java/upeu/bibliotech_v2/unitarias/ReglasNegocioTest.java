package upeu.bibliotech_v2.unitarias;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Estudiante;
import upeu.bibliotech_v2.model.Libro;
import upeu.bibliotech_v2.repository.EstudianteRepository;
import upeu.bibliotech_v2.repository.LibroRepository;
import upeu.bibliotech_v2.service.EstudianteService;
import upeu.bibliotech_v2.service.LibroService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/** RN-01 y RN-02: casos CP01 a CP06 con patrón AAA. */
class ReglasNegocioTest {

    private LibroRepository libroRepo;
    private EstudianteRepository estRepo;
    private LibroService libroService;
    private EstudianteService estudianteService;

    @BeforeEach
    void preparar() {
        libroRepo = mock(LibroRepository.class);
        estRepo = mock(EstudianteRepository.class);
        libroService = new LibroService(libroRepo);
        estudianteService = new EstudianteService(estRepo);
        when(libroRepo.save(any(Libro.class))).thenAnswer(i -> i.getArgument(0));
        when(estRepo.save(any(Estudiante.class))).thenAnswer(i -> i.getArgument(0));
    }

    @Test
    void cp01_registraLibroValido() {
        // Arrange
        Libro libro = new Libro("978-1", "Java", "Deitel", 5);
        // Act
        Libro guardado = libroService.registrar(libro);
        // Assert
        assertEquals("DISPONIBLE", guardado.getEstado());
    }

    @Test
    void cp02_rechazaLibroSinIsbn() {
        // Arrange
        Libro libro = new Libro("  ", "Java", "Deitel", 5);
        // Act
        Regla error = assertThrows(Regla.class, () -> libroService.registrar(libro));
        // Assert
        assertEquals("ISBN obligatorio", error.getMessage());
    }

    @Test
    void cp03_rechazaEjemplaresNegativos() {
        // Arrange
        Libro libro = new Libro("978-1", "Java", "Deitel", -1);
        // Act
        Regla error = assertThrows(Regla.class, () -> libroService.registrar(libro));
        // Assert
        assertEquals("Ejemplares no pueden ser negativos", error.getMessage());
    }

    @Test
    void cp04_aceptaCeroEjemplaresComoNoDisponible() {
        // Arrange (valor borde)
        Libro libro = new Libro("978-1", "Java", "Deitel", 0);
        // Act
        Libro guardado = libroService.registrar(libro);
        // Assert
        assertEquals("NO DISPONIBLE", guardado.getEstado());
    }

    @Test
    void cp05_registraEstudianteComoActivo() {
        // Arrange
        Estudiante estudiante = new Estudiante("70000001", "Juan Perez", null);
        // Act
        Estudiante guardado = estudianteService.registrar(estudiante);
        // Assert
        assertEquals("ACTIVO", guardado.getEstado());
    }

    @Test
    void cp06_rechazaEstudianteSinDni() {
        // Arrange
        Estudiante estudiante = new Estudiante("", "Juan Perez", null);
        // Act
        Regla error = assertThrows(Regla.class, () -> estudianteService.registrar(estudiante));
        // Assert
        assertEquals("DNI obligatorio", error.getMessage());
    }
}
