package pkg_excepciones;

/**
 * Impide que un usuario tenga dos préstamos activos del mismo material.
 *
 * @author José David Hernández Aranzales
 */
public class PrestamoDuplicadoException extends Exception {

    private static final long serialVersionUID = 1L;

    public PrestamoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
