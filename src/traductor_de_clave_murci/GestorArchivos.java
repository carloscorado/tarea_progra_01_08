/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package traductor_de_clave_murci;

/**
 *
 * @author Usuario
 */
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import java.awt.Component;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class GestorArchivos {

    private File archivoActual = null;

    public File getArchivoActual() {
        return archivoActual;
    }

    public boolean abrir(Component parent, JTextArea textArea) {
        JFileChooser fileChooser = new JFileChooser();
        int seleccion = fileChooser.showOpenDialog(parent);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            archivoActual = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(archivoActual))) {
                textArea.read(reader, null);
                return true;
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(parent, "Error al abrir el archivo: " + ex.getMessage());
            }
        }
        return false;
    }

    public boolean guardar(Component parent, JTextArea textArea, boolean forzarGuardarComo) {
        if (forzarGuardarComo || archivoActual == null) {
            JFileChooser fileChooser = new JFileChooser();
            int seleccion = fileChooser.showSaveDialog(parent);
            if (seleccion == JFileChooser.APPROVE_OPTION) {
                archivoActual = fileChooser.getSelectedFile();
            } else {
                return false;
            }
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivoActual))) {
            textArea.write(writer);
            JOptionPane.showMessageDialog(parent, "Archivo guardado exitosamente.");
            return true;
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(parent, "Error al guardar el archivo: " + ex.getMessage());
            return false;
        }
    }
}
