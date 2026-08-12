package pkg_excepciones;

/**
 * Se usa cuando una regla de integridad impide eliminar un registro.
 *
 * @author José David Hernández Aranzales
 */
public class OperacionNoPermitidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public OperacionNoPermitidaException(String mensaje) {
        super(mensaje);
    }
}
