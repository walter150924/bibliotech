package upeu.bibliotech_v2.mockito;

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

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

/** PrestamoService con repositorios simulados (sin base de datos). */
@ExtendWith(MockitoExtension.class)
class PrestamoServiceMockTest {

    @Mock EstudianteRepository estRepo;
    @Mock LibroRepository libroRepo;
    @Mock PrestamoRepository prestRepo;
    @InjectMocks PrestamoService service;

    @Test
    void prestamoValidoGuardaLibroYPrestamo() {
        // Arrange
        Libro libro = new Libro("978-1", "Java", "Deitel", 2);
        when(libroRepo.findById(1L)).thenReturn(Optional.of(libro));
        when(estRepo.findById(1L)).thenReturn(Optional.of(new Estudiante("70000001", "Juan", "ACTIVO")));
        when(prestRepo.countByEstudianteIdAndEstado(1L, "ACTIVO")).thenReturn(1L);
        // Act
        service.registrarPrestamo(1L, 1L);
        // Assert
        verify(libroRepo).save(libro);
        verify(prestRepo).save(any(Prestamo.class));
    }

    @Test
    void libroSinEjemplaresNoGuardaNada() {
        // Arrange
        when(libroRepo.findById(2L)).thenReturn(Optional.of(new Libro("978-2", "BD", "Date", 0)));
        // Act
        assertThrows(Regla.class, () -> service.registrarPrestamo(1L, 2L));
        // Assert
        verify(estRepo, never()).findById(anyLong());
        verify(prestRepo, never()).save(any());
    }

    @Test
    void estudianteInactivoNoGuardaPrestamo() {
        // Arrange
        when(libroRepo.findById(1L)).thenReturn(Optional.of(new Libro("978-1", "Java", "Deitel", 2)));
        when(estRepo.findById(2L)).thenReturn(Optional.of(new Estudiante("70000002", "Carlos", "INACTIVO")));
        // Act
        assertThrows(Regla.class, () -> service.registrarPrestamo(2L, 1L));
        // Assert
        verify(prestRepo, never()).save(any());
    }

    @Test
    void tresPrestamosActivosNoBajaEjemplar() {
        // Arrange
        when(libroRepo.findById(1L)).thenReturn(Optional.of(new Libro("978-1", "Java", "Deitel", 2)));
        when(estRepo.findById(1L)).thenReturn(Optional.of(new Estudiante("70000001", "Juan", "ACTIVO")));
        when(prestRepo.countByEstudianteIdAndEstado(1L, "ACTIVO")).thenReturn(3L);
        // Act
        assertThrows(Regla.class, () -> service.registrarPrestamo(1L, 1L));
        // Assert
        verify(libroRepo, never()).save(any());
        verify(prestRepo, never()).save(any());
    }
}
