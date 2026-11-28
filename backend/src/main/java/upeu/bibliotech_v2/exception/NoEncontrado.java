package upeu.bibliotech_v2.exception;

/** Recurso inexistente: se responde 404. */
public class NoEncontrado extends RuntimeException {
    public NoEncontrado(String recurso) {
        super(recurso + " no existe");
    }
}
