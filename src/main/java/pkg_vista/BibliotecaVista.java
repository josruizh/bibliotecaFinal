package pkg_vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/**
 * Vista principal. Presenta los datos, pero no contiene reglas de negocio.
 *
 * @author José David Hernández Aranzales
 */
public class BibliotecaVista extends JFrame {

    private static final long serialVersionUID = 1L;

    private static final DateTimeFormatter FORMATO_HORA
            = DateTimeFormatter.ofPattern("HH:mm:ss");
    private static final Color VERDE = new Color(32, 120, 72);
    private static final Color ROJO = new Color(180, 45, 45);

    private JTextField txtMaterialId;
    private JComboBox<String> cmbMaterialTipo;
    private JTextField txtMaterialTitulo;
    private JTextField txtMaterialAutor;
    private JTextField txtMaterialAnio;
    private JTextField txtMaterialExistencias;
    private JLabel lblMaterialCodigo;
    private JTextField txtMaterialCodigo;
    private JLabel lblMaterialDetalle;
    private JTextField txtMaterialDetalle;
    private JButton btnMaterialNuevo;
    private JButton btnMaterialRegistrar;
    private JButton btnMaterialActualizar;
    private JButton btnMaterialEliminar;
    private JTable tblMateriales;

    private JTextField txtUsuarioId;
    private JTextField txtUsuarioNombre;
    private JTextField txtUsuarioCorreo;
    private JTextField txtUsuarioTelefono;
    private JButton btnUsuarioNuevo;
    private JButton btnUsuarioRegistrar;
    private JButton btnUsuarioActualizar;
    private JButton btnUsuarioEliminar;
    private JTable tblUsuarios;

    private JTextField txtPrestamoUsuarioId;
    private JTextField txtPrestamoMaterialId;
    private JButton btnPrestar;
    private JButton btnDevolver;
    private JButton btnActualizarPrestamos;
    private JTable tblPrestamos;
    private JTextArea txtRegistro;

    public BibliotecaVista() {
        initComponents();
        construirPestanas();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        pestanas = new javax.swing.JTabbedPane();
        panelEstado = new javax.swing.JPanel();
        lblConexion = new javax.swing.JLabel();
        btnProbarConexion = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Biblioteca POO - Sistema de gestión");
        setMinimumSize(new java.awt.Dimension(1050, 700));
        setPreferredSize(new java.awt.Dimension(1120, 740));

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 25)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Sistema de Gestión de Biblioteca");
        lblTitulo.setBorder(javax.swing.BorderFactory.createEmptyBorder(14, 10, 10, 10));
        getContentPane().add(lblTitulo, java.awt.BorderLayout.NORTH);
        getContentPane().add(pestanas, java.awt.BorderLayout.CENTER);

        panelEstado.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));

        lblConexion.setForeground(new java.awt.Color(180, 45, 45));
        lblConexion.setText("Base de datos: sin verificar");
        panelEstado.add(lblConexion);

        btnProbarConexion.setText("Probar conexión");
        panelEstado.add(btnProbarConexion);

        getContentPane().add(panelEstado, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void construirPestanas() {
        pestanas.addTab("Materiales", crearPanelMateriales());
        pestanas.addTab("Usuarios", crearPanelUsuarios());
        pestanas.addTab("Préstamos y devoluciones", crearPanelPrestamos());
    }

    private JPanel crearPanelMateriales() {
        txtMaterialId = crearCampo(false);
        cmbMaterialTipo = new JComboBox<>(new String[]{"LIBRO", "REVISTA"});
        txtMaterialTitulo = crearCampo(true);
        txtMaterialAutor = crearCampo(true);
        txtMaterialAnio = crearCampo(true);
        txtMaterialExistencias = crearCampo(true);
        txtMaterialExistencias.setText("1");
        lblMaterialCodigo = new JLabel("ISBN:");
        txtMaterialCodigo = crearCampo(true);
        lblMaterialDetalle = new JLabel("Género:");
        txtMaterialDetalle = crearCampo(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del material"));
        GridBagConstraints gbc = restriccionesFormulario();
        agregarFila(formulario, gbc, 0, "ID:", txtMaterialId);
        agregarFila(formulario, gbc, 1, "Tipo:", cmbMaterialTipo);
        agregarFila(formulario, gbc, 2, "Título:", txtMaterialTitulo);
        agregarFila(formulario, gbc, 3, "Autor:", txtMaterialAutor);
        agregarFila(formulario, gbc, 4, "Año:", txtMaterialAnio);
        agregarFila(formulario, gbc, 5, "Existencias:", txtMaterialExistencias);
        agregarFila(formulario, gbc, 6, lblMaterialCodigo, txtMaterialCodigo);
        agregarFila(formulario, gbc, 7, lblMaterialDetalle, txtMaterialDetalle);

        btnMaterialNuevo = new JButton("Nuevo");
        btnMaterialRegistrar = new JButton("Registrar");
        btnMaterialActualizar = new JButton("Actualizar");
        btnMaterialEliminar = new JButton("Eliminar");
        JPanel botones = crearPanelBotones(
                btnMaterialNuevo, btnMaterialRegistrar,
                btnMaterialActualizar, btnMaterialEliminar);
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 2;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        formulario.add(botones, gbc);

        tblMateriales = crearTabla();
        JScrollPane scroll = new JScrollPane(tblMateriales);
        scroll.setBorder(BorderFactory.createTitledBorder("Catálogo de materiales"));

        JSplitPane separador = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, formulario, scroll);
        separador.setDividerLocation(360);
        separador.setResizeWeight(0.0);
        separador.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(separador, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelUsuarios() {
        txtUsuarioId = crearCampo(false);
        txtUsuarioNombre = crearCampo(true);
        txtUsuarioCorreo = crearCampo(true);
        txtUsuarioTelefono = crearCampo(true);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del usuario"));
        GridBagConstraints gbc = restriccionesFormulario();
        agregarFila(formulario, gbc, 0, "ID:", txtUsuarioId);
        agregarFila(formulario, gbc, 1, "Nombre:", txtUsuarioNombre);
        agregarFila(formulario, gbc, 2, "Correo:", txtUsuarioCorreo);
        agregarFila(formulario, gbc, 3, "Teléfono:", txtUsuarioTelefono);

        btnUsuarioNuevo = new JButton("Nuevo");
        btnUsuarioRegistrar = new JButton("Registrar");
        btnUsuarioActualizar = new JButton("Actualizar");
        btnUsuarioEliminar = new JButton("Eliminar");
        JPanel botones = crearPanelBotones(
                btnUsuarioNuevo, btnUsuarioRegistrar,
                btnUsuarioActualizar, btnUsuarioEliminar);
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        gbc.weighty = 1;
        gbc.anchor = GridBagConstraints.NORTH;
        formulario.add(botones, gbc);

        tblUsuarios = crearTabla();
        JScrollPane scroll = new JScrollPane(tblUsuarios);
        scroll.setBorder(BorderFactory.createTitledBorder("Usuarios registrados"));

        JSplitPane separador = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT, formulario, scroll);
        separador.setDividerLocation(360);
        separador.setResizeWeight(0.0);
        separador.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(separador, BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelPrestamos() {
        JPanel operaciones = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        operaciones.setBorder(BorderFactory.createTitledBorder("Nueva operación"));
        txtPrestamoUsuarioId = new JTextField(8);
        txtPrestamoMaterialId = new JTextField(8);
        btnPrestar = new JButton("Prestar material");
        btnDevolver = new JButton("Registrar devolución");
        btnActualizarPrestamos = new JButton("Actualizar tabla");
        operaciones.add(new JLabel("ID usuario:"));
        operaciones.add(txtPrestamoUsuarioId);
        operaciones.add(new JLabel("ID material:"));
        operaciones.add(txtPrestamoMaterialId);
        operaciones.add(btnPrestar);
        operaciones.add(btnDevolver);
        operaciones.add(btnActualizarPrestamos);

        tblPrestamos = crearTabla();
        JScrollPane scrollPrestamos = new JScrollPane(tblPrestamos);
        scrollPrestamos.setBorder(BorderFactory.createTitledBorder(
                "Historial de préstamos"));

        txtRegistro = new JTextArea(6, 20);
        txtRegistro.setEditable(false);
        txtRegistro.setLineWrap(true);
        txtRegistro.setWrapStyleWord(true);
        txtRegistro.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        JScrollPane scrollRegistro = new JScrollPane(txtRegistro);
        scrollRegistro.setBorder(BorderFactory.createTitledBorder(
                "Análisis de operaciones y errores"));

        JSplitPane separador = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT, scrollPrestamos, scrollRegistro);
        separador.setResizeWeight(0.72);
        separador.setDividerLocation(360);
        separador.setBorder(BorderFactory.createEmptyBorder(0, 8, 8, 8));

        JPanel panel = new JPanel(new BorderLayout(8, 8));
        panel.add(operaciones, BorderLayout.NORTH);
        panel.add(separador, BorderLayout.CENTER);
        return panel;
    }

    private JTextField crearCampo(boolean editable) {
        JTextField campo = new JTextField(18);
        campo.setEditable(editable);
        if (!editable) {
            campo.setBackground(new Color(238, 238, 238));
        }
        return campo;
    }

    private JTable crearTabla() {
        JTable tabla = new JTable();
        tabla.setAutoCreateRowSorter(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setFillsViewportHeight(true);
        tabla.setRowHeight(24);
        tabla.getTableHeader().setReorderingAllowed(false);
        return tabla;
    }

    private JPanel crearPanelBotones(JButton... botones) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 8));
        for (JButton boton : botones) {
            panel.add(boton);
        }
        return panel;
    }

    private GridBagConstraints restriccionesFormulario() {
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 6, 5, 6);
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        return gbc;
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc,
            int fila, String etiqueta, java.awt.Component campo) {
        agregarFila(panel, gbc, fila, new JLabel(etiqueta), campo);
    }

    private void agregarFila(JPanel panel, GridBagConstraints gbc,
            int fila, JLabel etiqueta, java.awt.Component campo) {
        gbc.gridx = 0;
        gbc.gridy = fila;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        panel.add(etiqueta, gbc);
        gbc.gridx = 1;
        gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    public void actualizarEtiquetasTipo() {
        boolean libro = "LIBRO".equals(getTipoMaterial());
        lblMaterialCodigo.setText(libro ? "ISBN:" : "ISSN:");
        lblMaterialDetalle.setText(libro ? "Género:" : "Edición:");
    }

    public void limpiarMaterial() {
        txtMaterialId.setText("");
        cmbMaterialTipo.setSelectedIndex(0);
        txtMaterialTitulo.setText("");
        txtMaterialAutor.setText("");
        txtMaterialAnio.setText("");
        txtMaterialExistencias.setText("1");
        txtMaterialCodigo.setText("");
        txtMaterialDetalle.setText("");
        actualizarEtiquetasTipo();
        txtMaterialTitulo.requestFocusInWindow();
    }

    public void cargarMaterialEnFormulario(Object[] datos) {
        txtMaterialId.setText(String.valueOf(datos[0]));
        cmbMaterialTipo.setSelectedItem(String.valueOf(datos[1]));
        txtMaterialTitulo.setText(String.valueOf(datos[2]));
        txtMaterialAutor.setText(String.valueOf(datos[3]));
        txtMaterialAnio.setText(String.valueOf(datos[4]));
        txtMaterialExistencias.setText(String.valueOf(datos[5]));
        txtMaterialCodigo.setText(String.valueOf(datos[6]));
        txtMaterialDetalle.setText(String.valueOf(datos[7]));
        actualizarEtiquetasTipo();
    }

    public void limpiarUsuario() {
        txtUsuarioId.setText("");
        txtUsuarioNombre.setText("");
        txtUsuarioCorreo.setText("");
        txtUsuarioTelefono.setText("");
        txtUsuarioNombre.requestFocusInWindow();
    }

    public void cargarUsuarioEnFormulario(Object[] datos) {
        txtUsuarioId.setText(String.valueOf(datos[0]));
        txtUsuarioNombre.setText(String.valueOf(datos[1]));
        txtUsuarioCorreo.setText(String.valueOf(datos[2]));
        txtUsuarioTelefono.setText(String.valueOf(datos[3]));
    }

    public void limpiarPrestamo() {
        txtPrestamoUsuarioId.setText("");
        txtPrestamoMaterialId.setText("");
        txtPrestamoUsuarioId.requestFocusInWindow();
    }

    public void mostrarInformacion(String mensaje) {
        JOptionPane.showMessageDialog(
                this, mensaje, "Operación correcta", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this, mensaje, "Error controlado", JOptionPane.ERROR_MESSAGE);
    }

    public boolean confirmar(String mensaje) {
        return JOptionPane.showConfirmDialog(
                this, mensaje, "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE)
                == JOptionPane.YES_OPTION;
    }

    public void registrarEvento(String mensaje) {
        txtRegistro.append("[" + LocalTime.now().format(FORMATO_HORA)
                + "] " + mensaje + System.lineSeparator());
        txtRegistro.setCaretPosition(txtRegistro.getDocument().getLength());
    }

    public void mostrarConexion(boolean conectada, String detalle) {
        lblConexion.setForeground(conectada ? VERDE : ROJO);
        lblConexion.setText((conectada
                ? "Base de datos: conectada"
                : "Base de datos: sin conexión") + " - " + detalle);
    }

    public void setModeloMateriales(DefaultTableModel modelo) {
        tblMateriales.setModel(modelo);
    }

    public void setModeloUsuarios(DefaultTableModel modelo) {
        tblUsuarios.setModel(modelo);
    }

    public void setModeloPrestamos(DefaultTableModel modelo) {
        tblPrestamos.setModel(modelo);
    }

    public int getIdMaterial() {
        return textoAEnteroOpcional(txtMaterialId.getText());
    }

    public String getTipoMaterial() {
        return String.valueOf(cmbMaterialTipo.getSelectedItem());
    }

    public String getTituloMaterial() {
        return txtMaterialTitulo.getText().trim();
    }

    public String getAutorMaterial() {
        return txtMaterialAutor.getText().trim();
    }

    public int getAnioMaterial() {
        return Integer.parseInt(txtMaterialAnio.getText().trim());
    }

    public int getExistenciasMaterial() {
        return Integer.parseInt(txtMaterialExistencias.getText().trim());
    }

    public String getCodigoMaterial() {
        return txtMaterialCodigo.getText().trim();
    }

    public String getDetalleMaterial() {
        return txtMaterialDetalle.getText().trim();
    }

    public int getIdUsuario() {
        return textoAEnteroOpcional(txtUsuarioId.getText());
    }

    public String getNombreUsuario() {
        return txtUsuarioNombre.getText().trim();
    }

    public String getCorreoUsuario() {
        return txtUsuarioCorreo.getText().trim();
    }

    public String getTelefonoUsuario() {
        return txtUsuarioTelefono.getText().trim();
    }

    public int getPrestamoUsuarioId() {
        return Integer.parseInt(txtPrestamoUsuarioId.getText().trim());
    }

    public int getPrestamoMaterialId() {
        return Integer.parseInt(txtPrestamoMaterialId.getText().trim());
    }

    private int textoAEnteroOpcional(String texto) {
        return texto == null || texto.isBlank() ? 0 : Integer.parseInt(texto.trim());
    }

    public JButton getBtnProbarConexion() {
        return btnProbarConexion;
    }

    public JComboBox<String> getCmbMaterialTipo() {
        return cmbMaterialTipo;
    }

    public JButton getBtnMaterialNuevo() {
        return btnMaterialNuevo;
    }

    public JButton getBtnMaterialRegistrar() {
        return btnMaterialRegistrar;
    }

    public JButton getBtnMaterialActualizar() {
        return btnMaterialActualizar;
    }

    public JButton getBtnMaterialEliminar() {
        return btnMaterialEliminar;
    }

    public JTable getTblMateriales() {
        return tblMateriales;
    }

    public JButton getBtnUsuarioNuevo() {
        return btnUsuarioNuevo;
    }

    public JButton getBtnUsuarioRegistrar() {
        return btnUsuarioRegistrar;
    }

    public JButton getBtnUsuarioActualizar() {
        return btnUsuarioActualizar;
    }

    public JButton getBtnUsuarioEliminar() {
        return btnUsuarioEliminar;
    }

    public JTable getTblUsuarios() {
        return tblUsuarios;
    }

    public JButton getBtnPrestar() {
        return btnPrestar;
    }

    public JButton getBtnDevolver() {
        return btnDevolver;
    }

    public JButton getBtnActualizarPrestamos() {
        return btnActualizarPrestamos;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnProbarConexion;
    private javax.swing.JLabel lblConexion;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JPanel panelEstado;
    private javax.swing.JTabbedPane pestanas;
    // End of variables declaration//GEN-END:variables
}
