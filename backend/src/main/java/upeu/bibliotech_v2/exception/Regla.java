package upeu.bibliotech_v2.exception;

/** Regla de negocio violada: se responde 400. */
public class Regla extends RuntimeException {
    public Regla(String mensaje) {
        super(mensaje);
    }
}
