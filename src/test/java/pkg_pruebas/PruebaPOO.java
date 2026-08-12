package pkg_pruebas;

import java.lang.reflect.Modifier;
import java.util.List;
import pkg_excepciones.PrestamoDuplicadoException;
import pkg_excepciones.PrestamoNoEncontradoException;
import pkg_excepciones.SinExistenciasException;
import pkg_modelo.Libro;
import pkg_modelo.MaterialBiblioteca;
import pkg_modelo.ReglasPrestamo;
import pkg_modelo.Revista;

/**
 * Pruebas sin base de datos para verificar POO y excepciones personalizadas.
 */
public class PruebaPOO {

    public static void main(String[] args) throws Exception {
        MaterialBiblioteca libro = new Libro(
                1, "Libro de prueba", "Autor", 2025, 1, "ISBN-1", "Novela");
        MaterialBiblioteca revista = new Revista(
                2, "Revista de prueba", "Editorial", 2026, 1, "ISSN-1", "Edición 1");

        List<MaterialBiblioteca> materiales = List.of(libro, revista);
        verificar("LIBRO".equals(materiales.get(0).getTipo()),
                "El polimorfismo debe reconocer el libro.");
        verificar("REVISTA".equals(materiales.get(1).getTipo()),
                "El polimorfismo debe reconocer la revista.");
        verificar(materiales.get(0).getDiasPrestamo() == 14,
                "El libro debe prestarse por 14 días.");
        verificar(materiales.get(1).getDiasPrestamo() == 7,
                "La revista debe prestarse por 7 días.");

        boolean atributosPrivados = java.util.Arrays.stream(
                MaterialBiblioteca.class.getDeclaredFields())
                .allMatch(campo -> Modifier.isPrivate(campo.getModifiers()));
        verificar(atributosPrivados,
                "Los atributos del material deben ser privados.");

        ReglasPrestamo reglas = new ReglasPrestamo();
        MaterialBiblioteca agotado = new Libro(
                3, "Agotado", "Autor", 2024, 0, "ISBN-2", "Prueba");
        verificarExcepcionSinExistencias(reglas, agotado);
        verificarExcepcionDuplicado(reglas, libro);
        verificarExcepcionDevolucion(reglas);

        System.out.println("PRUEBAS SUPERADAS");
        System.out.println("- Abstracción, herencia y polimorfismo: correctos");
        System.out.println("- Encapsulamiento: correcto");
        System.out.println("- SinExistenciasException: correcta");
        System.out.println("- PrestamoDuplicadoException: correcta");
        System.out.println("- PrestamoNoEncontradoException: correcta");
    }

    private static void verificarExcepcionSinExistencias(
            ReglasPrestamo reglas, MaterialBiblioteca material) throws Exception {
        try {
            reglas.validarNuevoPrestamo(material, false);
            throw new AssertionError("Faltó SinExistenciasException.");
        } catch (SinExistenciasException ex) {
            // Resultado esperado.
        }
    }

    private static void verificarExcepcionDuplicado(
            ReglasPrestamo reglas, MaterialBiblioteca material) throws Exception {
        try {
            reglas.validarNuevoPrestamo(material, true);
            throw new AssertionError("Faltó PrestamoDuplicadoException.");
        } catch (PrestamoDuplicadoException ex) {
            // Resultado esperado.
        }
    }

    private static void verificarExcepcionDevolucion(ReglasPrestamo reglas)
            throws Exception {
        try {
            reglas.validarDevolucion(0);
            throw new AssertionError("Faltó PrestamoNoEncontradoException.");
        } catch (PrestamoNoEncontradoException ex) {
            // Resultado esperado.
        }
    }

    private static void verificar(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }
}
