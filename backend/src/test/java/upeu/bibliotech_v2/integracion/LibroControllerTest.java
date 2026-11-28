package upeu.bibliotech_v2.integracion;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import upeu.bibliotech_v2.controller.LibroController;
import upeu.bibliotech_v2.exception.NoEncontrado;
import upeu.bibliotech_v2.exception.Regla;
import upeu.bibliotech_v2.model.Libro;
import upeu.bibliotech_v2.service.LibroService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(LibroController.class)
class LibroControllerTest {

    @Autowired MockMvc mockMvc;
    @MockitoBean LibroService libroService;

    @Test
    void listaLibrosConSuEstado() throws Exception {
        when(libroService.listar()).thenReturn(List.of(new Libro("978-1", "Java", "Deitel", 0)));

        mockMvc.perform(get("/api/libros"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].isbn").value("978-1"))
                .andExpect(jsonPath("$[0].estado").value("NO DISPONIBLE"));
    }

    @Test
    void registraLibroValidoCon201() throws Exception {
        when(libroService.registrar(any(Libro.class))).thenAnswer(i -> {
            Libro l = i.getArgument(0);
            l.setId(10L);
            return l;
        });

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"isbn\":\"978-9\",\"titulo\":\"Angular\",\"autor\":\"Equipo\",\"ejemplaresDisponibles\":2}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.estado").value("DISPONIBLE"));
    }

    @Test
    void rechazaLibroInvalidoCon400() throws Exception {
        when(libroService.registrar(any(Libro.class))).thenThrow(new Regla("ISBN obligatorio"));

        mockMvc.perform(post("/api/libros")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\":\"Angular\",\"autor\":\"Equipo\",\"ejemplaresDisponibles\":2}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.mensaje").value("ISBN obligatorio"));
    }

    @Test
    void libroInexistenteDevuelve404() throws Exception {
        when(libroService.buscar(99L)).thenThrow(new NoEncontrado("Libro"));

        mockMvc.perform(get("/api/libros/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.mensaje").value("Libro no existe"));
    }
}
