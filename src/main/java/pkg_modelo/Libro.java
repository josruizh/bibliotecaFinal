package pkg_modelo;

/**
 * Hereda de MaterialBiblioteca y especializa el comportamiento de un libro.
 *
 * @author José David Hernández Aranzales
 */
public class Libro extends MaterialBiblioteca {

    public Libro(int idMaterial, String titulo, String autor,
            int anioPublicacion, int existencias, String isbn, String genero) {
        super(idMaterial, titulo, autor, anioPublicacion, existencias, isbn, genero);
    }

    @Override
    public String getTipo() {
        return "LIBRO";
    }

    @Override
    public int getDiasPrestamo() {
        return 14;
    }

    @Override
    public String getNombreDetalle() {
        return "Género";
    }
}
