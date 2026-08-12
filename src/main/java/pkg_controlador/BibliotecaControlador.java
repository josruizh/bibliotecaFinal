package pkg_controlador;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import pkg_excepciones.EntidadNoEncontradaException;
import pkg_excepciones.OperacionNoPermitidaException;
import pkg_excepciones.PrestamoDuplicadoException;
import pkg_excepciones.PrestamoNoEncontradoException;
import pkg_excepciones.SinExistenciasException;
import pkg_excepciones.ValidacionException;
import pkg_modelo.BibliotecaServicio;
import pkg_modelo.Libro;
import pkg_modelo.MaterialBiblioteca;
import pkg_modelo.Prestamo;
import pkg_modelo.Revista;
import pkg_modelo.Usuario;
import pkg_vista.BibliotecaVista;

/**
 * Controlador que recibe eventos de Swing y coordina vista y modelo.
 *
 * @author José David Hernández Aranzales
 */
public class BibliotecaControlador {

    private final BibliotecaServicio servicio;
    private final BibliotecaVista vista;

    public BibliotecaControlador(BibliotecaServicio servicio, BibliotecaVista vista) {
        this.servicio = servicio;
        this.vista = vista;
        enlazarEventos();
    }

    public void iniciar() {
        probarConexion();
        cargarTodoSilenciosamente();
        vista.registrarEvento("Aplicación iniciada.");
    }

    private void enlazarEventos() {
        vista.getBtnProbarConexion().addActionListener(e -> probarConexion());
        vista.getCmbMaterialTipo().addActionListener(
                e -> vista.actualizarEtiquetasTipo());

        vista.getBtnMaterialNuevo().addActionListener(e -> vista.limpiarMaterial());
        vista.getBtnMaterialRegistrar().addActionListener(e -> registrarMaterial());
        vista.getBtnMaterialActualizar().addActionListener(e -> actualizarMaterial());
        vista.getBtnMaterialEliminar().addActionListener(e -> eliminarMaterial());
        vista.getTblMateriales().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarMaterialSeleccionado();
            }
        });

        vista.getBtnUsuarioNuevo().addActionListener(e -> vista.limpiarUsuario());
        vista.getBtnUsuarioRegistrar().addActionListener(e -> registrarUsuario());
        vista.getBtnUsuarioActualizar().addActionListener(e -> actualizarUsuario());
        vista.getBtnUsuarioEliminar().addActionListener(e -> eliminarUsuario());
        vista.getTblUsuarios().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                cargarUsuarioSeleccionado();
            }
        });

        vista.getBtnPrestar().addActionListener(e -> realizarPrestamo());
        vista.getBtnDevolver().addActionListener(e -> realizarDevolucion());
        vista.getBtnActualizarPrestamos().addActionListener(
                e -> cargarTodoSilenciosamente());
    }

    private void probarConexion() {
        try {
            boolean conectada = servicio.probarConexion();
            vista.mostrarConexion(conectada, conectada ? "MySQL respondió" : "sin respuesta");
            if (conectada) {
                vista.registrarEvento("Conexión con MySQL verificada.");
            }
        } catch (SQLException | RuntimeException ex) {
            vista.mostrarConexion(false, "revise database.properties y ejecute el script SQL");
            vista.registrarEvento("ERROR DE CONEXIÓN - " + mensajeSql(ex));
        }
    }

    private void registrarMaterial() {
        try {
            MaterialBiblioteca material = leerMaterial(0);
            int id = servicio.registrarMaterial(material);
            vista.mostrarInformacion("Material registrado con el ID " + id + ".");
            vista.registrarEvento("CRUD MATERIAL - Registro correcto: " + material);
            vista.limpiarMaterial();
        } catch (NumberFormatException ex) {
            manejarError("El año y las existencias deben ser números enteros.", ex);
        } catch (ValidacionException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void actualizarMaterial() {
        try {
            MaterialBiblioteca material = leerMaterial(vista.getIdMaterial());
            servicio.actualizarMaterial(material);
            vista.mostrarInformacion("Material actualizado correctamente.");
            vista.registrarEvento("CRUD MATERIAL - Actualización: " + material);
        } catch (NumberFormatException ex) {
            manejarError("El ID, año y existencias deben ser números enteros.", ex);
        } catch (ValidacionException | EntidadNoEncontradaException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void eliminarMaterial() {
        try {
            int id = vista.getIdMaterial();
            if (!vista.confirmar("¿Desea eliminar el material con ID " + id + "?")) {
                return;
            }
            servicio.eliminarMaterial(id);
            vista.mostrarInformacion("Material eliminado correctamente.");
            vista.registrarEvento("CRUD MATERIAL - Eliminación del ID " + id + ".");
            vista.limpiarMaterial();
        } catch (NumberFormatException ex) {
            manejarError("Seleccione un material válido.", ex);
        } catch (ValidacionException | EntidadNoEncontradaException
                | OperacionNoPermitidaException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void registrarUsuario() {
        try {
            Usuario usuario = leerUsuario(0);
            int id = servicio.registrarUsuario(usuario);
            vista.mostrarInformacion("Usuario registrado con el ID " + id + ".");
            vista.registrarEvento("CRUD USUARIO - Registro: " + usuario.getNombre());
            vista.limpiarUsuario();
        } catch (ValidacionException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void actualizarUsuario() {
        try {
            Usuario usuario = leerUsuario(vista.getIdUsuario());
            servicio.actualizarUsuario(usuario);
            vista.mostrarInformacion("Usuario actualizado correctamente.");
            vista.registrarEvento("CRUD USUARIO - Actualización del ID "
                    + usuario.getIdUsuario() + ".");
        } catch (NumberFormatException ex) {
            manejarError("Seleccione un usuario válido.", ex);
        } catch (ValidacionException | EntidadNoEncontradaException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void eliminarUsuario() {
        try {
            int id = vista.getIdUsuario();
            if (!vista.confirmar("¿Desea eliminar el usuario con ID " + id + "?")) {
                return;
            }
            servicio.eliminarUsuario(id);
            vista.mostrarInformacion("Usuario eliminado correctamente.");
            vista.registrarEvento("CRUD USUARIO - Eliminación del ID " + id + ".");
            vista.limpiarUsuario();
        } catch (NumberFormatException ex) {
            manejarError("Seleccione un usuario válido.", ex);
        } catch (ValidacionException | EntidadNoEncontradaException
                | OperacionNoPermitidaException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void realizarPrestamo() {
        try {
            int idUsuario = vista.getPrestamoUsuarioId();
            int idMaterial = vista.getPrestamoMaterialId();
            int idPrestamo = servicio.prestar(idUsuario, idMaterial);
            vista.mostrarInformacion(
                    "Préstamo registrado con el ID " + idPrestamo + ".");
            vista.registrarEvento("PRÉSTAMO CORRECTO - Usuario " + idUsuario
                    + ", material " + idMaterial + ".");
            vista.limpiarPrestamo();
        } catch (NumberFormatException ex) {
            manejarError("Los identificadores deben ser números enteros.", ex);
        } catch (SinExistenciasException ex) {
            manejarError("Regla de negocio: " + ex.getMessage(), ex);
        } catch (PrestamoDuplicadoException | EntidadNoEncontradaException
                | ValidacionException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private void realizarDevolucion() {
        try {
            int idUsuario = vista.getPrestamoUsuarioId();
            int idMaterial = vista.getPrestamoMaterialId();
            servicio.devolver(idUsuario, idMaterial);
            vista.mostrarInformacion("Devolución registrada correctamente.");
            vista.registrarEvento("DEVOLUCIÓN CORRECTA - Usuario " + idUsuario
                    + ", material " + idMaterial + ".");
            vista.limpiarPrestamo();
        } catch (NumberFormatException ex) {
            manejarError("Los identificadores deben ser números enteros.", ex);
        } catch (PrestamoNoEncontradoException ex) {
            manejarError("Regla de negocio: " + ex.getMessage(), ex);
        } catch (ValidacionException | SQLException ex) {
            manejarError(mensajeSql(ex), ex);
        } finally {
            cargarTodoSilenciosamente();
        }
    }

    private MaterialBiblioteca leerMaterial(int id) {
        if ("REVISTA".equals(vista.getTipoMaterial())) {
            return new Revista(
                    id,
                    vista.getTituloMaterial(),
                    vista.getAutorMaterial(),
                    vista.getAnioMaterial(),
                    vista.getExistenciasMaterial(),
                    vista.getCodigoMaterial(),
                    vista.getDetalleMaterial());
        }
        return new Libro(
                id,
                vista.getTituloMaterial(),
                vista.getAutorMaterial(),
                vista.getAnioMaterial(),
                vista.getExistenciasMaterial(),
                vista.getCodigoMaterial(),
                vista.getDetalleMaterial());
    }

    private Usuario leerUsuario(int id) {
        return new Usuario(
                id,
                vista.getNombreUsuario(),
                vista.getCorreoUsuario(),
                vista.getTelefonoUsuario());
    }

    private void cargarTodoSilenciosamente() {
        try {
            cargarMateriales();
            cargarUsuarios();
            cargarPrestamos();
            vista.mostrarConexion(true, "datos actualizados");
        } catch (SQLException | RuntimeException ex) {
            vista.mostrarConexion(false, "no fue posible consultar MySQL");
        }
    }

    private void cargarMateriales() throws SQLException {
        List<MaterialBiblioteca> materiales = servicio.listarMateriales();
        DefaultTableModel tabla = tablaNoEditable(new String[]{
            "ID", "Tipo", "Título", "Autor", "Año", "Existencias",
            "ISBN/ISSN", "Género/Edición", "Días préstamo"
        });
        for (MaterialBiblioteca material : materiales) {
            // Polimorfismo: la misma referencia invoca la versión de Libro o Revista.
            tabla.addRow(new Object[]{
                material.getIdMaterial(), material.getTipo(), material.getTitulo(),
                material.getAutor(), material.getAnioPublicacion(),
                material.getExistencias(), material.getCodigo(),
                material.getDetalle(), material.getDiasPrestamo()
            });
        }
        vista.setModeloMateriales(tabla);
    }

    private void cargarUsuarios() throws SQLException {
        DefaultTableModel tabla = tablaNoEditable(new String[]{
            "ID", "Nombre", "Correo", "Teléfono"
        });
        for (Usuario usuario : servicio.listarUsuarios()) {
            tabla.addRow(new Object[]{
                usuario.getIdUsuario(), usuario.getNombre(),
                usuario.getCorreo(), usuario.getTelefono()
            });
        }
        vista.setModeloUsuarios(tabla);
    }

    private void cargarPrestamos() throws SQLException {
        DefaultTableModel tabla = tablaNoEditable(new String[]{
            "ID", "ID usuario", "Usuario", "ID material", "Material",
            "Tipo", "Préstamo", "Límite", "Devolución", "Estado"
        });
        for (Prestamo prestamo : servicio.listarPrestamos()) {
            tabla.addRow(new Object[]{
                prestamo.getIdPrestamo(),
                prestamo.getUsuario().getIdUsuario(),
                prestamo.getUsuario().getNombre(),
                prestamo.getMaterial().getIdMaterial(),
                prestamo.getMaterial().getTitulo(),
                prestamo.getMaterial().getTipo(),
                prestamo.getFechaPrestamo(),
                prestamo.getFechaLimite(),
                prestamo.getFechaDevolucion() == null
                        ? "Pendiente" : prestamo.getFechaDevolucion(),
                prestamo.getEstado()
            });
        }
        vista.setModeloPrestamos(tabla);
    }

    private void cargarMaterialSeleccionado() {
        JTable tabla = vista.getTblMateriales();
        int filaVista = tabla.getSelectedRow();
        if (filaVista < 0) {
            return;
        }
        int fila = tabla.convertRowIndexToModel(filaVista);
        Object[] datos = new Object[8];
        for (int columna = 0; columna < datos.length; columna++) {
            datos[columna] = tabla.getModel().getValueAt(fila, columna);
        }
        vista.cargarMaterialEnFormulario(datos);
    }

    private void cargarUsuarioSeleccionado() {
        JTable tabla = vista.getTblUsuarios();
        int filaVista = tabla.getSelectedRow();
        if (filaVista < 0) {
            return;
        }
        int fila = tabla.convertRowIndexToModel(filaVista);
        Object[] datos = new Object[4];
        for (int columna = 0; columna < datos.length; columna++) {
            datos[columna] = tabla.getModel().getValueAt(fila, columna);
        }
        vista.cargarUsuarioEnFormulario(datos);
    }

    private DefaultTableModel tablaNoEditable(String[] columnas) {
        return new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private void manejarError(String mensaje, Exception ex) {
        vista.mostrarError(mensaje);
        vista.registrarEvento("ERROR - " + mensaje + " ["
                + ex.getClass().getSimpleName() + "]");
    }

    private String mensajeSql(Exception ex) {
        if (ex instanceof SQLException sqlEx) {
            if ("23000".equals(sqlEx.getSQLState())) {
                return "El correo o ISBN/ISSN ya está registrado, o el registro tiene relaciones.";
            }
            return "Error de base de datos: " + sqlEx.getMessage();
        }
        return ex.getMessage() == null ? "Ocurrió un error inesperado." : ex.getMessage();
    }
}
