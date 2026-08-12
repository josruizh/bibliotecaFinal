package pkg_excepciones;

/**
 * Regla de negocio: no se puede prestar un material sin existencias.
 *
 * @author José David Hernández Aranzales
 */
public class SinExistenciasException extends Exception {

    private static final long serialVersionUID = 1L;

    public SinExistenciasException(String mensaje) {
        super(mensaje);
    }
}
