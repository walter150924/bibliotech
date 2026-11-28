package upeu.bibliotech_v2.integracion;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import upeu.bibliotech_v2.repository.LibroRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Flujo completo (controlador + servicio + JPA) sobre H2 con datos-prueba.sql.
 * @Transactional deshace los cambios al final de cada prueba.
 */
@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class PrestamoServiceIntegrationTest {

    @Autowired MockMvc mockMvc;
    @Autowired LibroRepository libroRepo;

    @Test
    void registrarPrestamoBajaUnEjemplar() throws Exception {
        mockMvc.perform(post("/api/prestamos").param("estudianteId", "1").param("libroId", "1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("ACTIVO"));

        assertEquals(2, libroRepo.findById(1L).orElseThrow().getEjemplaresDisponibles());
    }

    @Test
    void libroSinEjemplaresSeRechaza() throws Exception {
        mockMvc.perform(post("/api/prestamos").param("estudianteId", "1").param("libroId", "2"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").value("Sin ejemplares"));

        assertEquals(0, libroRepo.findById(2L).orElseThrow().getEjemplaresDisponibles());
    }

    @Test
    void devolverRestituyeElEjemplar() throws Exception {
        mockMvc.perform(put("/api/prestamos/1/devolucion"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("DEVUELTO"));

        assertEquals(4, libroRepo.findById(1L).orElseThrow().getEjemplaresDisponibles());
    }
}
