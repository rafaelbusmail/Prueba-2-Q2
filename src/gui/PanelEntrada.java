package gui;

import logica.AnalizadorArchivos;
import logica.ResultadoAnalisis;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class PanelEntrada extends JPanel {

    private JTextField txtRuta;
    private JTextField txtBusqueda;
    private JButton btnExaminar;
    private JButton btnAnalizar;
    private JLabel lblError;
    private JLabel lblRutaEstado;

    private AnalizadorArchivos analizador;
    private PanelResultados panelResultados;

    public PanelEntrada(PanelResultados panelResultados) {
        this.panelResultados = panelResultados;
        this.analizador = new AnalizadorArchivos();
        configurarPanel();
        crearComponentes();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
    }

    private void crearComponentes() {

        JLabel lblTitulo = new JLabel("Analizador de Sistema de Archivos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 8, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridBagLayout());
        panelFormulario.setBackground(Color.WHITE);
        panelFormulario.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(7, 8, 7, 8);

        JLabel lblSeccion1 = new JLabel("1. Directorio raíz a analizar");
        lblSeccion1.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccion1.setForeground(new Color(52, 152, 219));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panelFormulario.add(lblSeccion1, gbc);

        JLabel lblRuta = new JLabel("Ruta (ej: C:\\Users o /home/usuario):");
        lblRuta.setFont(new Font("Arial", Font.PLAIN, 13));
        lblRuta.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panelFormulario.add(lblRuta, gbc);

        txtRuta = new JTextField();
        txtRuta.setFont(new Font("Monospaced", Font.PLAIN, 13));
        txtRuta.setPreferredSize(new Dimension(380, 32));
        txtRuta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        panelFormulario.add(txtRuta, gbc);

        btnExaminar = crearBoton("Examinar...", new Color(52, 152, 219), new Color(41, 128, 185));
        btnExaminar.addActionListener(e -> abrirSelectorDirectorio());
        gbc.gridx = 2;
        gbc.gridy = 2;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        panelFormulario.add(btnExaminar, gbc);

        lblRutaEstado = new JLabel(" ");
        lblRutaEstado.setFont(new Font("Arial", Font.ITALIC, 11));
        lblRutaEstado.setForeground(new Color(39, 174, 96));
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panelFormulario.add(lblRutaEstado, gbc);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 220, 220));
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(5, 8, 5, 8);
        panelFormulario.add(sep, gbc);
        gbc.insets = new Insets(7, 8, 7, 8);

        JLabel lblSeccion2 = new JLabel("2. Texto de búsqueda en archivos");
        lblSeccion2.setFont(new Font("Arial", Font.BOLD, 13));
        lblSeccion2.setForeground(new Color(230, 126, 34));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panelFormulario.add(lblSeccion2, gbc);

        JLabel lblBusqueda = new JLabel("Nombre o parte del nombre del archivo:");
        lblBusqueda.setFont(new Font("Arial", Font.PLAIN, 13));
        lblBusqueda.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 3;
        panelFormulario.add(lblBusqueda, gbc);

        txtBusqueda = new JTextField();
        txtBusqueda.setFont(new Font("Arial", Font.PLAIN, 13));
        txtBusqueda.setPreferredSize(new Dimension(380, 32));
        txtBusqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 3;
        gbc.weightx = 1.0;
        panelFormulario.add(txtBusqueda, gbc);

        lblError = new JLabel(" ");
        lblError.setFont(new Font("Arial", Font.BOLD, 12));
        lblError.setForeground(new Color(231, 76, 60));
        lblError.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.gridwidth = 3;
        panelFormulario.add(lblError, gbc);

        btnAnalizar = crearBoton("  ANALIZAR  ", new Color(39, 174, 96), new Color(34, 153, 84));
        btnAnalizar.setFont(new Font("Arial", Font.BOLD, 14));
        btnAnalizar.addActionListener(e -> ejecutarAnalisis());

        JPanel panelBoton = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        panelBoton.setOpaque(false);
        panelBoton.add(btnAnalizar);
        gbc.gridx = 0;
        gbc.gridy = 9;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(10, 8, 5, 8);
        panelFormulario.add(panelBoton, gbc);

        add(panelFormulario, BorderLayout.CENTER);
    }

    private JButton crearBoton(String texto, Color colorNormal, Color colorHover) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.PLAIN, 13));
        boton.setBackground(colorNormal);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        boton.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                boton.setBackground(colorHover);
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                boton.setBackground(colorNormal);
            }
        });
        return boton;
    }

    private void abrirSelectorDirectorio() {
        try {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
            fileChooser.setDialogTitle("Seleccionar directorio raíz");

            String rutaActual = txtRuta.getText().trim();
            if (!rutaActual.isEmpty()) {
                File dirActual = new File(rutaActual);
                if (dirActual.exists()) {
                    fileChooser.setCurrentDirectory(dirActual);
                }
            }

            int resultado = fileChooser.showOpenDialog(this);
            if (resultado == JFileChooser.APPROVE_OPTION) {
                String rutaSeleccionada = fileChooser.getSelectedFile().getAbsolutePath();
                txtRuta.setText(rutaSeleccionada);
                lblRutaEstado.setText("Directorio válido: " + rutaSeleccionada);
                lblRutaEstado.setForeground(new Color(39, 174, 96));
                lblError.setText(" ");
            }
        } catch (Exception e) {
            mostrarError("Error al abrir el selector de directorio");
        }
    }

    private void ejecutarAnalisis() {
        try {
            String ruta = txtRuta.getText();
            String textoBusqueda = txtBusqueda.getText();

            if (ruta != null) {
                ruta = ruta.trim();
            } else {
                ruta = "";
            }

            if (textoBusqueda != null) {
                textoBusqueda = textoBusqueda.trim();
            } else {
                textoBusqueda = "";
            }

            if (ruta.isEmpty()) {
                mostrarError("Debe ingresar o seleccionar un directorio raíz");
                txtRuta.requestFocus();
                return;
            }

            // Validar que existe y es directorio
            File dirPrueba = new File(ruta);
            if (!dirPrueba.exists()) {
                mostrarError("La ruta no existe en el sistema");
                return;
            }
            if (!dirPrueba.isDirectory()) {
                mostrarError("La ruta no corresponde a un directorio válido");
                return;
            }

            if (textoBusqueda.isEmpty()) {
                mostrarError("Debe ingresar un texto de búsqueda");
                txtBusqueda.requestFocus();
                return;
            }

            lblError.setText(" ");
            lblRutaEstado.setText("Analizando: " + ruta + "...");
            lblRutaEstado.setForeground(new Color(230, 126, 34));

            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            btnAnalizar.setEnabled(false);
            btnAnalizar.setText("Analizando...");

            final String rutaFinal = ruta;
            final String busquedaFinal = textoBusqueda;

            SwingWorker<ResultadoAnalisis, Void> worker
                    = new SwingWorker<ResultadoAnalisis, Void>() {
                @Override
                protected ResultadoAnalisis doInBackground() throws Exception {
                    return analizador.analizar(rutaFinal, busquedaFinal);
                }

                @Override
                protected void done() {
                    try {
                        ResultadoAnalisis resultado = get();
                        panelResultados.mostrarResultados(resultado, rutaFinal, busquedaFinal);
                        lblRutaEstado.setText("Análisis completado: " + rutaFinal);
                        lblRutaEstado.setForeground(new Color(39, 174, 96));
                    } catch (Exception ex) {
                        mostrarError("Error durante el análisis");
                        System.err.println("Error: " + ex.getMessage());
                    } finally {
                        setCursor(Cursor.getDefaultCursor());
                        btnAnalizar.setEnabled(true);
                        btnAnalizar.setText("  ANALIZAR  ");
                    }
                }
            };

            worker.execute();

        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
            System.err.println("Error en ejecutarAnalisis: " + e.getMessage());
            setCursor(Cursor.getDefaultCursor());
            btnAnalizar.setEnabled(true);
            btnAnalizar.setText("  ANALIZAR  ");
        }
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setForeground(new Color(231, 76, 60));
    }
}
