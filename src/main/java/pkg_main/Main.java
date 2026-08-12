package pkg_main;

import java.awt.EventQueue;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import pkg_controlador.BibliotecaControlador;
import pkg_modelo.BibliotecaServicio;
import pkg_vista.BibliotecaVista;

/**
 * Punto de entrada que crea y conecta las tres capas del patrón MVC.
 *
 * @author José David Hernández Aranzales
 */
public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                configurarApariencia();
                BibliotecaServicio modelo = new BibliotecaServicio();
                BibliotecaVista vista = new BibliotecaVista();
                BibliotecaControlador controlador
                        = new BibliotecaControlador(modelo, vista);
                vista.setVisible(true);
                controlador.iniciar();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        null,
                        "No fue posible iniciar la aplicación: " + ex.getMessage(),
                        "Error de inicio",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private static void configurarApariencia() {
        try {
            for (UIManager.LookAndFeelInfo info
                    : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    return;
                }
            }
        } catch (ReflectiveOperationException
                | javax.swing.UnsupportedLookAndFeelException ex) {
            System.err.println("No se pudo aplicar Nimbus: " + ex.getMessage());
        }
    }
}
