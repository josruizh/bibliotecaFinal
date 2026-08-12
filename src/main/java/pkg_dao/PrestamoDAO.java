package pkg_dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import pkg_conexion.ConexionBD;
import pkg_excepciones.EntidadNoEncontradaException;
import pkg_excepciones.PrestamoDuplicadoException;
import pkg_excepciones.PrestamoNoEncontradoException;
import pkg_excepciones.SinExistenciasException;
import pkg_modelo.Libro;
import pkg_modelo.MaterialBiblioteca;
import pkg_modelo.Prestamo;
import pkg_modelo.ReglasPrestamo;
import pkg_modelo.Revista;
import pkg_modelo.Usuario;

/**
 * Gestiona préstamos y devoluciones utilizando transacciones SQL.
 *
 * @author José David Hernández Aranzales
 */
public class PrestamoDAO {

    private final ReglasPrestamo reglasPrestamo = new ReglasPrestamo();

    public int registrarPrestamo(int idUsuario, int idMaterial)
            throws SQLException, SinExistenciasException,
            PrestamoDuplicadoException, EntidadNoEncontradaException {
        Connection conexion = null;
        try {
            conexion = ConexionBD.obtenerConexion();
            conexion.setAutoCommit(false);

            verificarUsuario(conexion, idUsuario);
            MaterialBiblioteca material = bloquearYObtenerMaterial(conexion, idMaterial);

            reglasPrestamo.validarNuevoPrestamo(
                    material,
                    existePrestamoActivo(conexion, idUsuario, idMaterial));

            int idPrestamo = insertarPrestamo(conexion, idUsuario, material);
            actualizarExistencias(conexion, idMaterial, -1);
            conexion.commit();
            return idPrestamo;
        } catch (SQLException | SinExistenciasException
                | PrestamoDuplicadoException | EntidadNoEncontradaException
                | RuntimeException ex) {
            hacerRollback(conexion);
            throw ex;
        } finally {
            cerrarConexion(conexion);
        }
    }

    public void registrarDevolucion(int idUsuario, int idMaterial)
            throws SQLException, PrestamoNoEncontradoException {
        Connection conexion = null;
        try {
            conexion = ConexionBD.obtenerConexion();
            conexion.setAutoCommit(false);

            int idPrestamo = buscarPrestamoActivo(
                    conexion, idUsuario, idMaterial);
            reglasPrestamo.validarDevolucion(idPrestamo);

            String actualizar = "UPDATE prestamo SET estado = 'DEVUELTO', "
                    + "fecha_devolucion = CURRENT_DATE WHERE id_prestamo = ?";
            try (PreparedStatement sentencia = conexion.prepareStatement(actualizar)) {
                sentencia.setInt(1, idPrestamo);
                sentencia.executeUpdate();
            }
            actualizarExistencias(conexion, idMaterial, 1);
            conexion.commit();
        } catch (SQLException | PrestamoNoEncontradoException
                | RuntimeException ex) {
            hacerRollback(conexion);
            throw ex;
        } finally {
            cerrarConexion(conexion);
        }
    }

    public List<Prestamo> listar() throws SQLException {
        String sql = "SELECT p.id_prestamo, p.fecha_prestamo, p.fecha_limite, "
                + "p.fecha_devolucion, p.estado, "
                + "u.id_usuario, u.nombre, u.correo, u.telefono, "
                + "m.id_material, m.tipo, m.titulo, m.autor, "
                + "m.anio_publicacion, m.existencias, m.codigo, m.detalle "
                + "FROM prestamo p "
                + "INNER JOIN usuario u ON u.id_usuario = p.id_usuario "
                + "INNER JOIN material m ON m.id_material = p.id_material "
                + "ORDER BY p.id_prestamo DESC";
        List<Prestamo> prestamos = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                Usuario usuario = new Usuario(
                        resultado.getInt("id_usuario"),
                        resultado.getString("nombre"),
                        resultado.getString("correo"),
                        resultado.getString("telefono"));
                MaterialBiblioteca material = mapearMaterial(resultado);
                Date devolucion = resultado.getDate("fecha_devolucion");
                prestamos.add(new Prestamo(
                        resultado.getInt("id_prestamo"),
                        usuario,
                        material,
                        resultado.getDate("fecha_prestamo").toLocalDate(),
                        resultado.getDate("fecha_limite").toLocalDate(),
                        devolucion == null ? null : devolucion.toLocalDate(),
                        resultado.getString("estado")));
            }
        }
        return prestamos;
    }

    public boolean tieneHistorialMaterial(int idMaterial) throws SQLException {
        return existeHistorial("id_material", idMaterial);
    }

    public boolean tieneHistorialUsuario(int idUsuario) throws SQLException {
        return existeHistorial("id_usuario", idUsuario);
    }

    private boolean existeHistorial(String columna, int id) throws SQLException {
        String sql = "SELECT 1 FROM prestamo WHERE " + columna + " = ? LIMIT 1";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next();
            }
        }
    }

    private void verificarUsuario(Connection conexion, int idUsuario)
            throws SQLException, EntidadNoEncontradaException {
        String sql = "SELECT 1 FROM usuario WHERE id_usuario = ?";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (!resultado.next()) {
                    throw new EntidadNoEncontradaException(
                            "No existe un usuario con el ID " + idUsuario + ".");
                }
            }
        }
    }

    private MaterialBiblioteca bloquearYObtenerMaterial(
            Connection conexion, int idMaterial)
            throws SQLException, EntidadNoEncontradaException {
        String sql = "SELECT id_material, tipo, titulo, autor, anio_publicacion, "
                + "existencias, codigo, detalle FROM material "
                + "WHERE id_material = ? FOR UPDATE";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idMaterial);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (!resultado.next()) {
                    throw new EntidadNoEncontradaException(
                            "No existe un material con el ID " + idMaterial + ".");
                }
                return mapearMaterial(resultado);
            }
        }
    }

    private boolean existePrestamoActivo(Connection conexion,
            int idUsuario, int idMaterial) throws SQLException {
        return buscarPrestamoActivo(conexion, idUsuario, idMaterial) != 0;
    }

    private int buscarPrestamoActivo(Connection conexion,
            int idUsuario, int idMaterial) throws SQLException {
        String sql = "SELECT id_prestamo FROM prestamo "
                + "WHERE id_usuario = ? AND id_material = ? "
                + "AND estado = 'ACTIVO' LIMIT 1 FOR UPDATE";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            sentencia.setInt(2, idMaterial);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? resultado.getInt("id_prestamo") : 0;
            }
        }
    }

    private int insertarPrestamo(Connection conexion, int idUsuario,
            MaterialBiblioteca material) throws SQLException {
        String sql = "INSERT INTO prestamo "
                + "(id_usuario, id_material, fecha_prestamo, fecha_limite, estado) "
                + "VALUES (?, ?, ?, ?, 'ACTIVO')";
        LocalDate fecha = LocalDate.now();
        try (PreparedStatement sentencia = conexion.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            sentencia.setInt(1, idUsuario);
            sentencia.setInt(2, material.getIdMaterial());
            sentencia.setDate(3, Date.valueOf(fecha));
            sentencia.setDate(4, Date.valueOf(
                    fecha.plusDays(material.getDiasPrestamo())));
            sentencia.executeUpdate();
            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                if (llaves.next()) {
                    return llaves.getInt(1);
                }
            }
        }
        throw new SQLException("No se pudo obtener el ID del préstamo.");
    }

    private void actualizarExistencias(Connection conexion,
            int idMaterial, int cambio) throws SQLException {
        String sql = "UPDATE material SET existencias = existencias + ? "
                + "WHERE id_material = ?";
        try (PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, cambio);
            sentencia.setInt(2, idMaterial);
            if (sentencia.executeUpdate() != 1) {
                throw new SQLException("No fue posible actualizar las existencias.");
            }
        }
    }

    private MaterialBiblioteca mapearMaterial(ResultSet resultado)
            throws SQLException {
        int id = resultado.getInt("id_material");
        String titulo = resultado.getString("titulo");
        String autor = resultado.getString("autor");
        int anio = resultado.getInt("anio_publicacion");
        int existencias = resultado.getInt("existencias");
        String codigo = resultado.getString("codigo");
        String detalle = resultado.getString("detalle");

        if ("REVISTA".equalsIgnoreCase(resultado.getString("tipo"))) {
            return new Revista(id, titulo, autor, anio, existencias, codigo, detalle);
        }
        return new Libro(id, titulo, autor, anio, existencias, codigo, detalle);
    }

    private void hacerRollback(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.rollback();
            } catch (SQLException ex) {
                System.err.println("No se pudo revertir la transacción: "
                        + ex.getMessage());
            }
        }
    }

    private void cerrarConexion(Connection conexion) {
        if (conexion != null) {
            try {
                conexion.close();
            } catch (SQLException ex) {
                System.err.println("No se pudo cerrar la conexión: "
                        + ex.getMessage());
            }
        }
    }
}
