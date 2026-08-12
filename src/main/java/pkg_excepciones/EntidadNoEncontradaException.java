package pkg_excepciones;

/**
 * Indica que un identificador no corresponde a un registro existente.
 *
 * @author José David Hernández Aranzales
 */
public class EntidadNoEncontradaException extends Exception {

    private static final long serialVersionUID = 1L;

    public EntidadNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}
