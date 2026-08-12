package pkg_modelo;

import pkg_excepciones.PrestamoDuplicadoException;
import pkg_excepciones.PrestamoNoEncontradoException;
import pkg_excepciones.SinExistenciasException;

/**
 * Reúne reglas de negocio independientes de Swing y de la base de datos.
 * Aquí se utiliza throw para producir excepciones definidas por el proyecto.
 *
 * @author José David Hernández Aranzales
 */
public class ReglasPrestamo {

    public void validarNuevoPrestamo(MaterialBiblioteca material,
            boolean prestamoDuplicado)
            throws SinExistenciasException, PrestamoDuplicadoException {
        if (!material.estaDisponible()) {
            throw new SinExistenciasException(
                    "No hay existencias disponibles de \""
                    + material.getTitulo() + "\".");
        }
        if (prestamoDuplicado) {
            throw new PrestamoDuplicadoException(
                    "El usuario ya tiene un préstamo activo de este material.");
        }
    }

    public void validarDevolucion(int idPrestamo)
            throws PrestamoNoEncontradoException {
        if (idPrestamo <= 0) {
            throw new PrestamoNoEncontradoException(
                    "El usuario no tiene un préstamo activo de ese material.");
        }
    }
}
