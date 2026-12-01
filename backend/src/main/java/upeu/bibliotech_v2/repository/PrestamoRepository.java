package upeu.bibliotech_v2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upeu.bibliotech_v2.model.Prestamo;

import java.time.LocalDate;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    long countByEstudianteIdAndEstado(Long estudianteId, String estado);

    // ¿El estudiante tiene préstamos ACTIVOS cuya fecha de vencimiento ya pasó?
    boolean existsByEstudianteIdAndEstadoAndFechaVencimientoBefore(
            Long estudianteId, String estado, LocalDate fecha);
}
