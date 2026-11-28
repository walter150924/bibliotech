package upeu.bibliotech_v2.service;

import org.springframework.stereotype.Service;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Estudiante;
import upeu.bibliotech_v2.repository.EstudianteRepository;

@Service
public class EstudianteService {

    private final EstudianteRepository estRepo;

    public EstudianteService(EstudianteRepository estRepo) {
        this.estRepo = estRepo;
    }

    // RN-02
    public Estudiante registrar(Estudiante estudiante) {
        Validaciones.validarEstudiante(estudiante);
        if (estRepo.existsByDni(estudiante.getDni())) throw new Regla("DNI ya registrado");
        estudiante.setEstado("ACTIVO");
        return estRepo.save(estudiante);
    }
}
