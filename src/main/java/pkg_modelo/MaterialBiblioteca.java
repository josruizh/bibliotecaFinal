package pkg_modelo;

/**
 * Abstracción de cualquier material que puede administrarse y prestarse.
 * Sus atributos privados demuestran encapsulamiento.
 *
 * @author José David Hernández Aranzales
 */
public abstract class MaterialBiblioteca {

    private int idMaterial;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int existencias;
    private String codigo;
    private String detalle;

    protected MaterialBiblioteca(int idMaterial, String titulo, String autor,
            int anioPublicacion, int existencias, String codigo, String detalle) {
        this.idMaterial = idMaterial;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.existencias = existencias;
        this.codigo = codigo;
        this.detalle = detalle;
    }

    public abstract String getTipo();

    public abstract int getDiasPrestamo();

    public abstract String getNombreDetalle();

    public int getIdMaterial() {
        return idMaterial;
    }

    public void setIdMaterial(int idMaterial) {
        this.idMaterial = idMaterial;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public int getExistencias() {
        return existencias;
    }

    public void setExistencias(int existencias) {
        this.existencias = existencias;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    public boolean estaDisponible() {
        return existencias > 0;
    }

    @Override
    public String toString() {
        return getTipo() + " - " + titulo;
    }
}
