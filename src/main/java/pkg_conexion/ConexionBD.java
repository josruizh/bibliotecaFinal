package pkg_conexion;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Centraliza la configuración y creación de conexiones JDBC con MySQL.
 *
 * @author José David Hernández Aranzales
 */
public final class ConexionBD {

    private static final String ARCHIVO_CONFIGURACION = "database.properties";
    private static final Properties PROPIEDADES = cargarPropiedades();

    private ConexionBD() {
    }

    private static Properties cargarPropiedades() {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionBD.class.getClassLoader()
                .getResourceAsStream(ARCHIVO_CONFIGURACION)) {
            if (entrada == null) {
                throw new IllegalStateException(
                        "No se encontró el archivo " + ARCHIVO_CONFIGURACION + ".");
            }
            propiedades.load(entrada);
            return propiedades;
        } catch (IOException ex) {
            throw new IllegalStateException(
                    "No fue posible leer la configuración de la base de datos.", ex);
        }
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(
                PROPIEDADES.getProperty("db.url"),
                PROPIEDADES.getProperty("db.user"),
                PROPIEDADES.getProperty("db.password"));
    }

    public static boolean probarConexion() throws SQLException {
        try (Connection conexion = obtenerConexion()) {
            return conexion.isValid(3);
        }
    }
}
