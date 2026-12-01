package upeu.bibliotech_v2.unitarias;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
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
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/** Regla: un estudiante con préstamos vencidos no puede solicitar otro préstamo. */
@ExtendWith(MockitoExtension.class)
class PrestamoVencidoTest {

    @Mock EstudianteRepository estRepo;
    @Mock LibroRepository libroRepo;
    @Mock PrestamoRepository prestRepo;
    @InjectMocks PrestamoService service;

    @Test
    void escenarioValido_sinPrestamosVencidos_registraPrestamo() {
        // Arrange
        Libro libro = new Libro("978-1", "Java", "Deitel", 3);
        when(libroRepo.findById(1L)).thenReturn(Optional.of(libro));
        when(estRepo.findById(1L)).thenReturn(Optional.of(new Estudiante("70000001", "Juan", "ACTIVO")));
        when(prestRepo.existsByEstudianteIdAndEstadoAndFechaVencimientoBefore(eq(1L), eq("ACTIVO"), any(LocalDate.class)))
                .thenReturn(false);
        when(prestRepo.countByEstudianteIdAndEstado(1L, "ACTIVO")).thenReturn(1L);
        when(prestRepo.save(any(Prestamo.class))).thenAnswer(i -> i.getArgument(0));

        // Act
        Prestamo p = service.registrarPrestamo(1L, 1L);

        // Assert
        assertEquals("ACTIVO", p.getEstado());
        assertEquals(LocalDate.now().plusDays(7), p.getFechaVencimiento());
        assertEquals(2, libro.getEjemplaresDisponibles());
    }

    @Test
    void escenarioInvalido_conPrestamosVencidos_rechazaPrestamo() {
        // Arrange
        when(libroRepo.findById(1L)).thenReturn(Optional.of(new Libro("978-1", "Java", "Deitel", 3)));
        when(estRepo.findById(1L)).thenReturn(Optional.of(new Estudiante("70000001", "Juan", "ACTIVO")));
        when(prestRepo.existsByEstudianteIdAndEstadoAndFechaVencimientoBefore(eq(1L), eq("ACTIVO"), any(LocalDate.class)))
                .thenReturn(true);

        // Act
        Regla error = assertThrows(Regla.class, () -> service.registrarPrestamo(1L, 1L));

        // Assert
        assertEquals("Tiene préstamos vencidos", error.getMessage());
        verify(prestRepo, never()).save(any());
        verify(libroRepo, never()).save(any());
    }

    @Test
    void fechaVencimiento_getterYSetter() {
        Prestamo p = new Prestamo();
        LocalDate f = LocalDate.now().plusDays(7);
        p.setFechaVencimiento(f);
        assertEquals(f, p.getFechaVencimiento());
        assertEquals(7, Prestamo.DIAS_PRESTAMO);
    }
}
