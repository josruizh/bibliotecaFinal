package pkg_modelo;

/**
 * Hereda de MaterialBiblioteca y sobrescribe sus métodos de forma diferente.
 *
 * @author José David Hernández Aranzales
 */
public class Revista extends MaterialBiblioteca {

    public Revista(int idMaterial, String titulo, String autor,
            int anioPublicacion, int existencias, String issn, String edicion) {
        super(idMaterial, titulo, autor, anioPublicacion, existencias, issn, edicion);
    }

    @Override
    public String getTipo() {
        return "REVISTA";
    }

    @Override
    public int getDiasPrestamo() {
        return 7;
    }

    @Override
    public String getNombreDetalle() {
        return "Edición";
    }
}
