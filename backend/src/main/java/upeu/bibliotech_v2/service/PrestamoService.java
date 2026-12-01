package upeu.bibliotech_v2.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upeu.bibliotech_v2.exception.NoEncontrado;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Estudiante;
import upeu.bibliotech_v2.model.Libro;
import upeu.bibliotech_v2.model.Prestamo;
import upeu.bibliotech_v2.repository.EstudianteRepository;
import upeu.bibliotech_v2.repository.LibroRepository;
import upeu.bibliotech_v2.repository.PrestamoRepository;

import java.time.LocalDate;

@Service
public class PrestamoService {

    private final EstudianteRepository estRepo;
    private final LibroRepository libroRepo;
    private final PrestamoRepository prestRepo;

    public PrestamoService(EstudianteRepository estRepo,
                           LibroRepository libroRepo,
                           PrestamoRepository prestRepo) {
        this.estRepo = estRepo;
        this.libroRepo = libroRepo;
        this.prestRepo = prestRepo;
    }

    // RN-03
    @Transactional
    public Prestamo registrarPrestamo(Long estId, Long libroId) {
        Libro l = libroRepo.findById(libroId).orElse(null);      // N1
        if (l == null) throw new NoEncontrado("Libro");          // D1, N2
        if (l.getEjemplaresDisponibles() <= 0)                   // D2
            throw new Regla("Sin ejemplares");                     // N3
        Estudiante e = estRepo.findById(estId).orElseThrow();    // N4
        if (!"ACTIVO".equals(e.getEstado()))                     // D3
            throw new Regla("Estudiante no ACTIVO");               // N5
        if (prestRepo.existsByEstudianteIdAndEstadoAndFechaVencimientoBefore(
                estId, "ACTIVO", LocalDate.now()))                 // D5: préstamos vencidos
            throw new Regla("Tiene préstamos vencidos");
        if (prestRepo.countByEstudianteIdAndEstado(estId, "ACTIVO") >= 3) // D4
            throw new Regla("Máximo 3 préstamos");                 // N6
        l.setEjemplaresDisponibles(l.getEjemplaresDisponibles() - 1); // N7
        libroRepo.save(l);
        return prestRepo.save(new Prestamo(e, l, LocalDate.now(), "ACTIVO"));
    }                                                            // N8

    // RN-04
    @Transactional
    public Prestamo devolverLibro(Long id) {
        Prestamo p = prestRepo.findById(id).orElse(null);        // N1
        if (p == null) throw new NoEncontrado("Préstamo");       // D1, N2 (404)
        if (!"ACTIVO".equals(p.getEstado()))                     // D2
            throw new Regla("Ya fue devuelto");                    // N3
        Libro l = p.getLibro();                                  // N4
        l.setEjemplaresDisponibles(l.getEjemplaresDisponibles() + 1);
        libroRepo.save(l);
        p.setEstado("DEVUELTO");
        return prestRepo.save(p);
    }                                                            // N5
}
