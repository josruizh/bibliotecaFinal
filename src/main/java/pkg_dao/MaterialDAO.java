package pkg_dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import pkg_conexion.ConexionBD;
import pkg_modelo.Libro;
import pkg_modelo.MaterialBiblioteca;
import pkg_modelo.Revista;

/**
 * Ejecuta el CRUD de materiales mediante consultas preparadas.
 *
 * @author José David Hernández Aranzales
 */
public class MaterialDAO {

    private static final String COLUMNAS = "id_material, tipo, titulo, autor, "
            + "anio_publicacion, existencias, codigo, detalle";

    public List<MaterialBiblioteca> listar() throws SQLException {
        String sql = "SELECT " + COLUMNAS + " FROM material ORDER BY id_material";
        List<MaterialBiblioteca> materiales = new ArrayList<>();

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                materiales.add(mapear(resultado));
            }
        }
        return materiales;
    }

    public MaterialBiblioteca buscarPorId(int idMaterial) throws SQLException {
        String sql = "SELECT " + COLUMNAS + " FROM material WHERE id_material = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idMaterial);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? mapear(resultado) : null;
            }
        }
    }

    public int insertar(MaterialBiblioteca material) throws SQLException {
        String sql = "INSERT INTO material "
                + "(tipo, titulo, autor, anio_publicacion, existencias, codigo, detalle) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {
            asignarParametros(sentencia, material);
            sentencia.executeUpdate();
            try (ResultSet llaves = sentencia.getGeneratedKeys()) {
                if (llaves.next()) {
                    material.setIdMaterial(llaves.getInt(1));
                    return material.getIdMaterial();
                }
            }
        }
        throw new SQLException("La base de datos no devolvió el ID del material.");
    }

    public boolean actualizar(MaterialBiblioteca material) throws SQLException {
        String sql = "UPDATE material SET tipo = ?, titulo = ?, autor = ?, "
                + "anio_publicacion = ?, existencias = ?, codigo = ?, detalle = ? "
                + "WHERE id_material = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarParametros(sentencia, material);
            sentencia.setInt(8, material.getIdMaterial());
            return sentencia.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int idMaterial) throws SQLException {
        String sql = "DELETE FROM material WHERE id_material = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idMaterial);
            return sentencia.executeUpdate() == 1;
        }
    }

    private void asignarParametros(PreparedStatement sentencia,
            MaterialBiblioteca material) throws SQLException {
        sentencia.setString(1, material.getTipo());
        sentencia.setString(2, material.getTitulo());
        sentencia.setString(3, material.getAutor());
        sentencia.setInt(4, material.getAnioPublicacion());
        sentencia.setInt(5, material.getExistencias());
        sentencia.setString(6, material.getCodigo());
        sentencia.setString(7, material.getDetalle());
    }

    private MaterialBiblioteca mapear(ResultSet resultado) throws SQLException {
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
}
