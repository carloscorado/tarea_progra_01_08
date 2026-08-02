/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package traductor_de_clave_murci;

/**
 *
 * @author Usuario
 */
/**public class TRADUCTOR_DE_CLAVE_MURCI {**/

    /**
     * @param args the command line arguments
     *
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}**/
import javax.swing.SwingUtilities;

public class TRADUCTOR_DE_CLAVE_MURCI {

    public static void main(String[] args) {
        // Ejecutar la interfaz gráfica
        SwingUtilities.invokeLater(() -> {
            new InterfazAnalizador().setVisible(true);
        });
    }
}