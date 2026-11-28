package upeu.bibliotech_v2.service;

import org.springframework.stereotype.Service;
import upeu.bibliotech_v2.exception.NoEncontrado;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Libro;
import upeu.bibliotech_v2.repository.LibroRepository;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepo;

    public LibroService(LibroRepository libroRepo) {
        this.libroRepo = libroRepo;
    }

    public List<Libro> listar() {
        return libroRepo.findAll();
    }

    public Libro buscar(Long id) {
        return libroRepo.findById(id).orElseThrow(() -> new NoEncontrado("Libro"));
    }

    // RN-01
    public Libro registrar(Libro libro) {
        Validaciones.validarLibro(libro);
        if (libroRepo.existsByIsbn(libro.getIsbn())) throw new Regla("ISBN ya registrado");
        return libroRepo.save(libro);
    }
}
