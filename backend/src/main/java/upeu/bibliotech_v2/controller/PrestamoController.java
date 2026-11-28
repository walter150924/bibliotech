package upeu.bibliotech_v2.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upeu.bibliotech_v2.model.Prestamo;
import upeu.bibliotech_v2.service.PrestamoService;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping
    public ResponseEntity<Prestamo> registrarPrestamo(@RequestParam Long estudianteId,
                                                      @RequestParam Long libroId) {
        return ResponseEntity.ok(prestamoService.registrarPrestamo(estudianteId, libroId));
    }

    @PutMapping("/{id}/devolucion")
    public ResponseEntity<Prestamo> devolver(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.devolverLibro(id));
    }
}
