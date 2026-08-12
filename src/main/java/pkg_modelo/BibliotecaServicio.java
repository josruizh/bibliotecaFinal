package pkg_modelo;

import java.sql.SQLException;
import java.time.Year;
import java.util.List;
import java.util.regex.Pattern;
import pkg_conexion.ConexionBD;
import pkg_dao.MaterialDAO;
import pkg_dao.PrestamoDAO;
import pkg_dao.UsuarioDAO;
import pkg_excepciones.EntidadNoEncontradaException;
import pkg_excepciones.OperacionNoPermitidaException;
import pkg_excepciones.PrestamoDuplicadoException;
import pkg_excepciones.PrestamoNoEncontradoException;
import pkg_excepciones.SinExistenciasException;
import pkg_excepciones.ValidacionException;

/**
 * Modelo de negocio que valida datos y coordina los DAO.
 *
 * @author José David Hernández Aranzales
 */
public class BibliotecaServicio {

    private static final Pattern CORREO_VALIDO = Pattern.compile(
            "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private final MaterialDAO materialDAO;
    private final UsuarioDAO usuarioDAO;
    private final PrestamoDAO prestamoDAO;

    public BibliotecaServicio() {
        materialDAO = new MaterialDAO();
        usuarioDAO = new UsuarioDAO();
        prestamoDAO = new PrestamoDAO();
    }

    public boolean probarConexion() throws SQLException {
        return ConexionBD.probarConexion();
    }

    public List<MaterialBiblioteca> listarMateriales() throws SQLException {
        return materialDAO.listar();
    }

    public List<Usuario> listarUsuarios() throws SQLException {
        return usuarioDAO.listar();
    }

    public List<Prestamo> listarPrestamos() throws SQLException {
        return prestamoDAO.listar();
    }

    public int registrarMaterial(MaterialBiblioteca material)
            throws ValidacionException, SQLException {
        validarMaterial(material);
        return materialDAO.insertar(material);
    }

    public void actualizarMaterial(MaterialBiblioteca material)
            throws ValidacionException, EntidadNoEncontradaException, SQLException {
        validarId(material.getIdMaterial(), "material");
        validarMaterial(material);
        if (!materialDAO.actualizar(material)) {
            throw new EntidadNoEncontradaException(
                    "El material seleccionado ya no existe.");
        }
    }

    public void eliminarMaterial(int idMaterial)
            throws ValidacionException, EntidadNoEncontradaException,
            OperacionNoPermitidaException, SQLException {
        validarId(idMaterial, "material");
        if (prestamoDAO.tieneHistorialMaterial(idMaterial)) {
            throw new OperacionNoPermitidaException(
                    "No se puede eliminar el material porque tiene préstamos registrados.");
        }
        if (!materialDAO.eliminar(idMaterial)) {
            throw new EntidadNoEncontradaException(
                    "El material seleccionado ya no existe.");
        }
    }

    public int registrarUsuario(Usuario usuario)
            throws ValidacionException, SQLException {
        validarUsuario(usuario);
        return usuarioDAO.insertar(usuario);
    }

    public void actualizarUsuario(Usuario usuario)
            throws ValidacionException, EntidadNoEncontradaException, SQLException {
        validarId(usuario.getIdUsuario(), "usuario");
        validarUsuario(usuario);
        if (!usuarioDAO.actualizar(usuario)) {
            throw new EntidadNoEncontradaException(
                    "El usuario seleccionado ya no existe.");
        }
    }

    public void eliminarUsuario(int idUsuario)
            throws ValidacionException, EntidadNoEncontradaException,
            OperacionNoPermitidaException, SQLException {
        validarId(idUsuario, "usuario");
        if (prestamoDAO.tieneHistorialUsuario(idUsuario)) {
            throw new OperacionNoPermitidaException(
                    "No se puede eliminar el usuario porque tiene préstamos registrados.");
        }
        if (!usuarioDAO.eliminar(idUsuario)) {
            throw new EntidadNoEncontradaException(
                    "El usuario seleccionado ya no existe.");
        }
    }

    public int prestar(int idUsuario, int idMaterial)
            throws ValidacionException, SQLException, SinExistenciasException,
            PrestamoDuplicadoException, EntidadNoEncontradaException {
        validarId(idUsuario, "usuario");
        validarId(idMaterial, "material");
        return prestamoDAO.registrarPrestamo(idUsuario, idMaterial);
    }

    public void devolver(int idUsuario, int idMaterial)
            throws ValidacionException, SQLException,
            PrestamoNoEncontradoException {
        validarId(idUsuario, "usuario");
        validarId(idMaterial, "material");
        prestamoDAO.registrarDevolucion(idUsuario, idMaterial);
    }

    private void validarMaterial(MaterialBiblioteca material)
            throws ValidacionException {
        if (material.getTitulo() == null || material.getTitulo().isBlank()) {
            throw new ValidacionException("El título es obligatorio.");
        }
        if (material.getAutor() == null || material.getAutor().isBlank()) {
            throw new ValidacionException("El autor es obligatorio.");
        }
        int anioMaximo = Year.now().getValue() + 1;
        if (material.getAnioPublicacion() < 1000
                || material.getAnioPublicacion() > anioMaximo) {
            throw new ValidacionException(
                    "El año debe estar entre 1000 y " + anioMaximo + ".");
        }
        if (material.getExistencias() < 0) {
            throw new ValidacionException("Las existencias no pueden ser negativas.");
        }
        if (material.getCodigo() == null || material.getCodigo().isBlank()) {
            throw new ValidacionException(
                    "El ISBN o ISSN es obligatorio.");
        }
        if (material.getDetalle() == null || material.getDetalle().isBlank()) {
            throw new ValidacionException(
                    "El género o número de edición es obligatorio.");
        }
    }

    private void validarUsuario(Usuario usuario) throws ValidacionException {
        if (usuario.getNombre() == null || usuario.getNombre().isBlank()) {
            throw new ValidacionException("El nombre es obligatorio.");
        }
        if (usuario.getCorreo() == null
                || !CORREO_VALIDO.matcher(usuario.getCorreo()).matches()) {
            throw new ValidacionException("Escriba un correo electrónico válido.");
        }
        if (usuario.getTelefono() == null
                || !usuario.getTelefono().matches("[0-9+() -]{7,20}")) {
            throw new ValidacionException(
                    "El teléfono debe contener entre 7 y 20 caracteres válidos.");
        }
    }

    private void validarId(int id, String entidad) throws ValidacionException {
        if (id <= 0) {
            throw new ValidacionException(
                    "Seleccione o escriba un ID de " + entidad + " válido.");
        }
    }
}
