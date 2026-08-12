package pkg_excepciones;

/**
 * Indica que no existe un préstamo activo para registrar la devolución.
 *
 * @author José David Hernández Aranzales
 */
public class PrestamoNoEncontradoException extends Exception {

    private static final long serialVersionUID = 1L;

    public PrestamoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
