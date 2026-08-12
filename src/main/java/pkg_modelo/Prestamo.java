package pkg_modelo;

import java.time.LocalDate;

/**
 * Entidad que relaciona un usuario con un material prestado.
 *
 * @author José David Hernández Aranzales
 */
public class Prestamo {

    private int idPrestamo;
    private Usuario usuario;
    private MaterialBiblioteca material;
    private LocalDate fechaPrestamo;
    private LocalDate fechaLimite;
    private LocalDate fechaDevolucion;
    private String estado;

    public Prestamo(int idPrestamo, Usuario usuario, MaterialBiblioteca material,
            LocalDate fechaPrestamo, LocalDate fechaLimite,
            LocalDate fechaDevolucion, String estado) {
        this.idPrestamo = idPrestamo;
        this.usuario = usuario;
        this.material = material;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
        this.fechaDevolucion = fechaDevolucion;
        this.estado = estado;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public MaterialBiblioteca getMaterial() {
        return material;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public String getEstado() {
        return estado;
    }

    public void setFechaDevolucion(LocalDate fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
