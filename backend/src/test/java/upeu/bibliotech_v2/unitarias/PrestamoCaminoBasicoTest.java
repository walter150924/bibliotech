package upeu.bibliotech_v2.unitarias;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import upeu.bibliotech_v2.exception.NoEncontrado;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Estudiante;
import upeu.bibliotech_v2.model.Libro;
import upeu.bibliotech_v2.model.Prestamo;
import upeu.bibliotech_v2.repository.EstudianteRepository;
import upeu.bibliotech_v2.repository.LibroRepository;
import upeu.bibliotech_v2.repository.PrestamoRepository;
import upeu.bibliotech_v2.service.PrestamoService;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/** Un caso por camino independiente: registrarPrestamo V(G)=5, devolverLibro V(G)=3. */
@ExtendWith(MockitoExtension.class)
class PrestamoCaminoBasicoTest {

    @Mock EstudianteRepository estRepo;
    @Mock LibroRepository libroRepo;
    @Mock PrestamoRepository prestRepo;
    @InjectMocks PrestamoService service;

    private final Estudiante activo = new Estudiante("70000001", "Juan", "ACTIVO");
    private final Estudiante inactivo = new Estudiante("70000002", "Carlos", "INACTIVO");

    // ---------- registrarPrestamo() ----------

    @Test
    void rechazaLibroInexistente() {          // C1: D1 no
        when(libroRepo.findById(999L)).thenReturn(Optional.empty());
        NoEncontrado e = assertThrows(NoEncontrado.class, () -> service.registrarPrestamo(1L, 999L));
        assertEquals("Libro no existe", e.getMessage());
    }

    @Test
    void rechazaSinEjemplares() {             // C2: D2 no
        when(libroRepo.findById(2L)).thenReturn(Optional.of(new Libro("978-2", "BD", "Date", 0)));
        Regla e = assertThrows(Regla.class, () -> service.registrarPrestamo(1L, 2L));
        assertEquals("Sin ejemplares", e.getMessage());
    }

    @Test
    void rechazaEstudianteInactivo() {        // C3: D3 no
        when(libroRepo.findById(1L)).thenReturn(Optional.of(new Libro("978-1", "Java", "Deitel", 3)));
        when(estRepo.findById(2L)).thenReturn(Optional.of(inactivo));
        Regla e = assertThrows(Regla.class, () -> service.registrarPrestamo(2L, 1L));
        assertEquals("Estudiante no ACTIVO", e.getMessage());
    }

    @Test
    void rechazaCuartoPrestamo() {            // C4: D4 no
        when(libroRepo.findById(1L)).thenReturn(Optional.of(new Libro("978-1", "Java", "Deitel", 3)));
        when(estRepo.findById(1L)).thenReturn(Optional.of(activo));
        when(prestRepo.countByEstudianteIdAndEstado(1L, "ACTIVO")).thenReturn(3L);
        Regla e = assertThrows(Regla.class, () -> service.registrarPrestamo(1L, 1L));
        assertEquals("Máximo 3 préstamos", e.getMessage());
    }

    @Test
    void registraPrestamoValido() {           // C5: todo sí
        Libro libro = new Libro("978-1", "Java", "Deitel", 3);
        when(libroRepo.findById(1L)).thenReturn(Optional.of(libro));
        when(estRepo.findById(1L)).thenReturn(Optional.of(activo));
        when(prestRepo.countByEstudianteIdAndEstado(1L, "ACTIVO")).thenReturn(0L);
        when(prestRepo.save(any(Prestamo.class))).thenAnswer(i -> i.getArgument(0));

        Prestamo p = service.registrarPrestamo(1L, 1L);

        assertEquals("ACTIVO", p.getEstado());
        assertEquals(2, libro.getEjemplaresDisponibles());
    }

    // ---------- devolverLibro() ----------

    @Test
    void rechazaDevolucionInexistente() {     // C1: D1 no
        when(prestRepo.findById(999L)).thenReturn(Optional.empty());
        NoEncontrado e = assertThrows(NoEncontrado.class, () -> service.devolverLibro(999L));
        assertEquals("Préstamo no existe", e.getMessage());
    }

    @Test
    void rechazaYaDevuelto() {                // C2: D2 no
        Prestamo p = new Prestamo(activo, new Libro("978-1", "Java", "Deitel", 3), LocalDate.now(), "DEVUELTO");
        when(prestRepo.findById(5L)).thenReturn(Optional.of(p));
        Regla e = assertThrows(Regla.class, () -> service.devolverLibro(5L));
        assertEquals("Ya fue devuelto", e.getMessage());
    }

    @Test
    void devuelvePrestamoActivo() {           // C3: todo sí
        Libro libro = new Libro("978-1", "Java", "Deitel", 4);
        Prestamo p = new Prestamo(activo, libro, LocalDate.now(), "ACTIVO");
        when(prestRepo.findById(5L)).thenReturn(Optional.of(p));
        when(prestRepo.save(p)).thenReturn(p);

        Prestamo resultado = service.devolverLibro(5L);

        assertEquals("DEVUELTO", resultado.getEstado());
        assertEquals(5, libro.getEjemplaresDisponibles());
    }
}
