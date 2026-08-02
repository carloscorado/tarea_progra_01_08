/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package traductor_de_clave_murci;

/**
 *
 * @author Usuario
 */
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class InterfazAnalizador extends JFrame {

    private JTextArea textArea;
    private JTextArea textTraduccion;

    private JLabel lblLongitud, lblTotalPalabras, lblPrimeraLetra, lblUltimaLetra, lblLetraCentral;
    private JLabel lblPrimeraPalabra, lblPalabraCentral, lblUltimaPalabra;
    private JLabel lblRepA, lblRepE, lblRepI, lblRepO, lblRepU;
    private JLabel lblPalabrasPar, lblPalabrasImpar;

    private final GestorArchivos gestorArchivos;

    public InterfazAnalizador() {
        gestorArchivos = new GestorArchivos();
        
        setTitle("PROGRAMACION II");
        setSize(650, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        construirMenu();
        construirComponentes();
    }

    private void construirMenu() {
        JMenuBar menuBar = new JMenuBar();

        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemAbrir = new JMenuItem("Abrir");
        JMenuItem itemGuardar = new JMenuItem("Guardar");
        JMenuItem itemGuardarComo = new JMenuItem("Guardar como");
        menuArchivo.add(itemAbrir);
        menuArchivo.add(itemGuardar);
        menuArchivo.add(itemGuardarComo);

        JMenu menuEditar = new JMenu("Editar");
        JMenuItem itemCopiar = new JMenuItem("Copiar");
        JMenuItem itemCortar = new JMenuItem("Cortar");
        JMenuItem itemPegar = new JMenuItem("Pegar");
        JMenuItem itemBuscar = new JMenuItem("Buscar");
        JMenuItem itemReemplazar = new JMenuItem("Reemplazar");
        menuEditar.add(itemCopiar);
        menuEditar.add(itemCortar);
        menuEditar.add(itemPegar);
        menuEditar.add(itemBuscar);
        menuEditar.add(itemReemplazar);

        menuBar.add(menuArchivo);
        menuBar.add(menuEditar);
        setJMenuBar(menuBar);

        // Eventos Menú
        itemAbrir.addActionListener(e -> gestorArchivos.abrir(this, textArea));
        itemGuardar.addActionListener(e -> gestorArchivos.guardar(this, textArea, false));
        itemGuardarComo.addActionListener(e -> gestorArchivos.guardar(this, textArea, true));

        itemCopiar.addActionListener(e -> textArea.copy());
        itemCortar.addActionListener(e -> textArea.cut());
        itemPegar.addActionListener(e -> textArea.paste());

        itemBuscar.addActionListener(e -> buscarTexto());
        itemReemplazar.addActionListener(e -> reemplazarTexto());
    }

    private void construirComponentes() {
        JLabel lblTitulo = new JLabel("MANEJO DE CADENAS", SwingConstants.CENTER);
        lblTitulo.setBounds(200, 10, 230, 20);
        add(lblTitulo);

        JLabel lblInstruccion = new JLabel("Ingrese un texto o abra un archivo");
        lblInstruccion.setBounds(20, 40, 250, 20);
        add(lblInstruccion);

        textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setBounds(20, 70, 590, 100);
        add(scrollPane);

        JButton btnProcesar = new JButton("Procesar");
        btnProcesar.setBounds(260, 180, 100, 30);
        add(btnProcesar);

        // Labels Estadísticas Izquierda
        lblLongitud = new JLabel("Longitud del texto.......:");
        lblLongitud.setBounds(20, 230, 280, 20);
        add(lblLongitud);

        lblTotalPalabras = new JLabel("Total de palabras.......:");
        lblTotalPalabras.setBounds(20, 255, 280, 20);
        add(lblTotalPalabras);

        lblPrimeraLetra = new JLabel("Primer letra del texto..:");
        lblPrimeraLetra.setBounds(20, 280, 280, 20);
        add(lblPrimeraLetra);

        lblUltimaLetra = new JLabel("Última letra del texto..:");
        lblUltimaLetra.setBounds(20, 305, 280, 20);
        add(lblUltimaLetra);

        lblLetraCentral = new JLabel("Letra central del texto..:");
        lblLetraCentral.setBounds(20, 330, 280, 20);
        add(lblLetraCentral);

        lblPrimeraPalabra = new JLabel("Primera palabra........:");
        lblPrimeraPalabra.setBounds(20, 355, 280, 20);
        add(lblPrimeraPalabra);

        lblPalabraCentral = new JLabel("Palabra central........:");
        lblPalabraCentral.setBounds(20, 380, 280, 20);
        add(lblPalabraCentral);

        lblUltimaPalabra = new JLabel("Última palabra.........:");
        lblUltimaPalabra.setBounds(20, 405, 280, 20);
        add(lblUltimaPalabra);

        // Labels Estadísticas Derecha
        lblRepA = new JLabel("Repeticiones de \"A\", \"a\" ó \"á\":");
        lblRepA.setBounds(330, 230, 280, 20);
        add(lblRepA);

        lblRepE = new JLabel("Repeticiones de \"E\", \"e\" ó \"é\":");
        lblRepE.setBounds(330, 255, 280, 20);
        add(lblRepE);

        lblRepI = new JLabel("Repeticiones de \"I\", \"i\" ó \"í\":");
        lblRepI.setBounds(330, 280, 280, 20);
        add(lblRepI);

        lblRepO = new JLabel("Repeticiones de \"O\", \"o\" ó \"ó\":");
        lblRepO.setBounds(330, 305, 280, 20);
        add(lblRepO);

        lblRepU = new JLabel("Repeticiones de \"Ú\", \"u\" ó \"ú\":");
        lblRepU.setBounds(330, 330, 280, 20);
        add(lblRepU);

        lblPalabrasPar = new JLabel("Palabras con cantidad de caracteres par:");
        lblPalabrasPar.setBounds(330, 355, 280, 20);
        add(lblPalabrasPar);

        lblPalabrasImpar = new JLabel("Palabras con cantidad de caracteres impar:");
        lblPalabrasImpar.setBounds(330, 380, 280, 20);
        add(lblPalabrasImpar);

        // Sección Traducción
        JLabel lblTraduccionTitulo = new JLabel("TRADUCCIÓN A CLAVE MURCIELAGO", SwingConstants.CENTER);
        lblTraduccionTitulo.setBounds(200, 440, 230, 20);
        add(lblTraduccionTitulo);

        textTraduccion = new JTextArea();
        textTraduccion.setEditable(false);
        JScrollPane scrollTraduccion = new JScrollPane(textTraduccion);
        scrollTraduccion.setBounds(20, 470, 590, 80);
        add(scrollTraduccion);

        btnProcesar.addActionListener(e -> realizarAnalisis());
    }

    private void realizarAnalisis() {
        String texto = textArea.getText();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "El área de texto está vacía.");
            return;
        }

        ProcesadorTexto.ResultadoAnalisis res = ProcesadorTexto.analizar(texto);

        lblLongitud.setText("Longitud del texto.......: " + res.longitud);
        lblTotalPalabras.setText("Total de palabras.......: " + res.totalPalabras);
        lblPrimeraLetra.setText("Primer letra del texto..: " + res.primeraLetra);
        lblUltimaLetra.setText("Última letra del texto..: " + res.ultimaLetra);
        lblLetraCentral.setText("Letra central del texto..: " + res.letraCentral);

        lblPrimeraPalabra.setText("Primera palabra........: " + res.primeraPalabra);
        lblPalabraCentral.setText("Palabra central........: " + res.palabraCentral);
        lblUltimaPalabra.setText("Última palabra.........: " + res.ultimaPalabra);

        lblRepA.setText("Repeticiones de \"A\", \"a\" ó \"á\": " + res.cA);
        lblRepE.setText("Repeticiones de \"E\", \"e\" ó \"é\": " + res.cE);
        lblRepI.setText("Repeticiones de \"I\", \"i\" ó \"í\": " + res.cI);
        lblRepO.setText("Repeticiones de \"O\", \"o\" ó \"ó\": " + res.cO);
        lblRepU.setText("Repeticiones de \"Ú\", \"u\" ó \"ú\": " + res.cU);

        lblPalabrasPar.setText("Palabras con cantidad de caracteres par: " + res.palabrasPar);
        lblPalabrasImpar.setText("Palabras con cantidad de caracteres impar: " + res.palabrasImpar);

        textTraduccion.setText(res.traduccionMurcielago);
    }

    private void buscarTexto() {
        String buscar = JOptionPane.showInputDialog(this, "Ingrese palabra a buscar:");
        if (buscar != null && !buscar.isEmpty()) {
            String texto = textArea.getText();
            int index = texto.indexOf(buscar);
            if (index >= 0) {
                textArea.requestFocus();
                textArea.select(index, index + buscar.length());
                JOptionPane.showMessageDialog(this, "Palabra encontrada en la posición: " + index);
            } else {
                JOptionPane.showMessageDialog(this, "Palabra no encontrada.");
            }
        }
    }

    private void reemplazarTexto() {
        String buscar = JOptionPane.showInputDialog(this, "Palabra a buscar:");
        if (buscar != null && !buscar.isEmpty()) {
            String reemplazar = JOptionPane.showInputDialog(this, "Reemplazar con:");
            if (reemplazar != null) {
                textArea.setText(textArea.getText().replace(buscar, reemplazar));
            }
        }
    }
}