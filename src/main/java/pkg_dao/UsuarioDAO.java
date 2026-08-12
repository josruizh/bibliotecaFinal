package pkg_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import pkg_conexion.ConexionBD;
import pkg_modelo.Usuario;

/**
 * Ejecuta el CRUD de usuarios mediante JDBC.
 *
 * @author José David Hernández Aranzales
 */
public class UsuarioDAO {

    public List<Usuario> listar() throws SQLException {
        String sql = "SELECT id_usuario, nombre, correo, telefono "
                + "FROM usuario ORDER BY id_usuario";
        List<Usuario> usuarios = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                usuarios.add(mapear(resultado));
            }
        }
        return usuarios;
    }

    public Usuario buscarPorId(int idUsuario) throws SQLException {
        String sql = "SELECT id_usuario, nombre, correo, telefono "
                + "FROM usuario WHERE id_usuario = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? mapear(resultado) : null;
            }
        }
    }

    public int insertar(Usuario usuario) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, correo, telefono) VALUES (?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarParametros(sentencia, usuario);
            sentencia.executeUpdate();
            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                if (llaves.next()) {
                    usuario.setIdUsuario(llaves.getInt(1));
                    return usuario.getIdUsuario();
                }
            }
        }
        throw new SQLException("La base de datos no devolvió el ID del usuario.");
    }

    public boolean actualizar(Usuario usuario) throws SQLException {
        String sql = "UPDATE usuario SET nombre = ?, correo = ?, telefono = ? "
                + "WHERE id_usuario = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarParametros(sentencia, usuario);
            sentencia.setInt(4, usuario.getIdUsuario());
            return sentencia.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int idUsuario) throws SQLException {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idUsuario);
            return sentencia.executeUpdate() == 1;
        }
    }

    private void asignarParametros(PreparedStatement sentencia, Usuario usuario)
            throws SQLException {
        sentencia.setString(1, usuario.getNombre());
        sentencia.setString(2, usuario.getCorreo());
        sentencia.setString(3, usuario.getTelefono());
    }

    private Usuario mapear(ResultSet resultado) throws SQLException {
        return new Usuario(
                resultado.getInt("id_usuario"),
                resultado.getString("nombre"),
                resultado.getString("correo"),
                resultado.getString("telefono"));
    }
}
