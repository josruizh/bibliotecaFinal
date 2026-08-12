package pkg_excepciones;

/**
 * Indica que los datos ingresados no cumplen las reglas del sistema.
 *
 * @author José David Hernández Aranzales
 */
public class ValidacionException extends Exception {

    private static final long serialVersionUID = 1L;

    public ValidacionException(String mensaje) {
        super(mensaje);
    }
}
