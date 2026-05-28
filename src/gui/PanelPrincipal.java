package gui;

import logica.AnalizadorArchivos;
import logica.ResultadoAnalisis;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class PanelPrincipal extends JPanel {

    private JTextField txtRuta;
    private JTextField txtBusqueda;
    private JButton btnAnalizar;
    private JLabel lblError;

    private JLabel lblResTxt;
    private JLabel lblResJava;
    private JLabel lblResPdf;
    private JLabel lblResOtros;
    private JLabel lblResTotal;

    private JTextArea areaBusqueda;
    private JLabel lblInfoBusqueda;

    private JLabel lblEstado;

    private AnalizadorArchivos analizador;

    public PanelPrincipal() {
        this.analizador = new AnalizadorArchivos();
        configurarPanel();
        crearComponentes();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(0, 0));
        setBackground(new Color(245, 245, 245));
    }

    private void crearComponentes() {
        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.setBackground(new Color(44, 62, 80));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblTitulo = new JLabel("Analizador de Sistema de Archivos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        panelSuperior.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelInputs = new JPanel(new GridBagLayout());
        panelInputs.setOpaque(false);
        panelInputs.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(6, 8, 6, 8);

        JLabel lblRuta = new JLabel("Directorio raíz:");
        lblRuta.setFont(new Font("Arial", Font.BOLD, 14));
        lblRuta.setForeground(new Color(189, 195, 199));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        panelInputs.add(lblRuta, gbc);

        txtRuta = new JTextField();
        txtRuta.setFont(new Font("Monospaced", Font.PLAIN, 14));
        txtRuta.setPreferredSize(new Dimension(500, 38));
        txtRuta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(127, 140, 141), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtRuta.setToolTipText("Ejemplo: C:\\Users  o  /home/usuario");
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        panelInputs.add(txtRuta, gbc);

        JLabel lblBusqueda = new JLabel("Texto de búsqueda:");
        lblBusqueda.setFont(new Font("Arial", Font.BOLD, 14));
        lblBusqueda.setForeground(new Color(189, 195, 199));
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 0;
        panelInputs.add(lblBusqueda, gbc);

        txtBusqueda = new JTextField();
        txtBusqueda.setFont(new Font("Arial", Font.PLAIN, 14));
        txtBusqueda.setPreferredSize(new Dimension(500, 38));
        txtBusqueda.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(127, 140, 141), 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtBusqueda.setToolTipText("Ej: informe, .java, reporte");
        txtBusqueda.addActionListener(e -> ejecutarAnalisis());
        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.gridwidth = 1;
        gbc.weightx = 1.0;
        panelInputs.add(txtBusqueda, gbc);

        btnAnalizar = new JButton("ANALIZAR");
        btnAnalizar.setFont(new Font("Arial", Font.BOLD, 14));
        btnAnalizar.setBackground(new Color(39, 174, 96));
        btnAnalizar.setForeground(Color.WHITE);
        btnAnalizar.setFocusPainted(false);
        btnAnalizar.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        btnAnalizar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnAnalizar.addActionListener(e -> ejecutarAnalisis());
        btnAnalizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btnAnalizar.setBackground(new Color(34, 153, 84));
            }

            public void mouseExited(java.awt.event.MouseEvent e) {
                btnAnalizar.setBackground(new Color(39, 174, 96));
            }
        });
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.gridheight = 2;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(6, 12, 6, 8);
        panelInputs.add(btnAnalizar, gbc);

        panelSuperior.add(panelInputs, BorderLayout.CENTER);

        lblError = new JLabel(" ", SwingConstants.CENTER);
        lblError.setFont(new Font("Arial", Font.ITALIC, 12));
        lblError.setForeground(new Color(231, 76, 60));
        panelSuperior.add(lblError, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelResultados = new JPanel(new GridLayout(1, 2, 15, 0));
        panelResultados.setBackground(new Color(245, 245, 245));
        panelResultados.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        panelResultados.add(crearPanelConteo());
        panelResultados.add(crearPanelBusqueda());

        add(panelResultados, BorderLayout.CENTER);

        lblEstado = new JLabel("  Listo. Ingrese una ruta y un texto de búsqueda.", SwingConstants.LEFT);
        lblEstado.setFont(new Font("Arial", Font.PLAIN, 12));
        lblEstado.setForeground(new Color(127, 140, 141));
        lblEstado.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(220, 220, 220)),
                BorderFactory.createEmptyBorder(6, 15, 6, 15)
        ));
        lblEstado.setBackground(Color.WHITE);
        lblEstado.setOpaque(true);
        add(lblEstado, BorderLayout.SOUTH);
    }

    private JPanel crearPanelConteo() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        JLabel lblTitulo = new JLabel("Conteo por extensión");
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        panel.add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFilas = new JPanel(new GridLayout(5, 1, 0, 12));
        panelFilas.setOpaque(false);
        panelFilas.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        lblResTxt = crearFilaConteo(".TXT", new Color(52, 152, 219), panelFilas);
        lblResJava = crearFilaConteo(".JAVA", new Color(231, 76, 60), panelFilas);
        lblResPdf = crearFilaConteo(".PDF", new Color(230, 126, 34), panelFilas);
        lblResOtros = crearFilaConteo("OTROS", new Color(149, 165, 166), panelFilas);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(220, 220, 220));
        panelFilas.add(sep);

        panel.add(panelFilas, BorderLayout.CENTER);

        lblResTotal = new JLabel("Total: —");
        lblResTotal.setFont(new Font("Arial", Font.BOLD, 15));
        lblResTotal.setForeground(new Color(44, 62, 80));
        lblResTotal.setHorizontalAlignment(SwingConstants.RIGHT);
        panel.add(lblResTotal, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel crearFilaConteo(String extension, Color color, JPanel contenedor) {
        JPanel fila = new JPanel(new BorderLayout(10, 0));
        fila.setOpaque(false);

        JLabel lblExt = new JLabel(extension);
        lblExt.setFont(new Font("Arial", Font.BOLD, 14));
        lblExt.setForeground(color);
        lblExt.setPreferredSize(new Dimension(65, 24));
        fila.add(lblExt, BorderLayout.WEST);

        JLabel lblValor = new JLabel("—");
        lblValor.setFont(new Font("Arial", Font.PLAIN, 14));
        lblValor.setForeground(new Color(100, 100, 100));
        fila.add(lblValor, BorderLayout.CENTER);

        contenedor.add(fila);
        return lblValor;
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new BorderLayout(0, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1),
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        ));

        lblInfoBusqueda = new JLabel("Resultados de búsqueda");
        lblInfoBusqueda.setFont(new Font("Arial", Font.BOLD, 16));
        lblInfoBusqueda.setForeground(new Color(44, 62, 80));
        lblInfoBusqueda.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, new Color(220, 220, 220)));
        panel.add(lblInfoBusqueda, BorderLayout.NORTH);

        areaBusqueda = new JTextArea();
        areaBusqueda.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaBusqueda.setEditable(false);
        areaBusqueda.setBackground(new Color(250, 250, 250));
        areaBusqueda.setForeground(new Color(60, 60, 60));
        areaBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaBusqueda.setText("Los archivos encontrados aparecerán aquí.");
        areaBusqueda.setLineWrap(true);
        areaBusqueda.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(areaBusqueda);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220), 1));
        scroll.setBackground(new Color(250, 250, 250));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private void ejecutarAnalisis() {
        try {
            String ruta = txtRuta.getText().trim();
            String textoBusqueda = txtBusqueda.getText().trim();

            if (ruta.isEmpty()) {
                mostrarError("Ingrese una ruta de directorio raíz  (Ej: C:\\  o  /home/usuario)");
                txtRuta.requestFocus();
                return;
            }

            File dir = new File(ruta);

            if (!dir.exists()) {
                mostrarError("La ruta \"" + ruta + "\" no existe en el sistema");
                return;
            }

            if (!dir.isDirectory()) {
                mostrarError("La ruta ingresada no es un directorio válido");
                return;
            }

            if (textoBusqueda.isEmpty()) {
                mostrarError("Ingrese un texto de búsqueda");
                txtBusqueda.requestFocus();
                return;
            }

            lblError.setText(" ");
            lblEstado.setText("  Analizando: " + ruta + "  ...");
            lblEstado.setForeground(new Color(230, 126, 34));
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            btnAnalizar.setEnabled(false);
            btnAnalizar.setText("...");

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
                        mostrarResultados(resultado, busquedaFinal);
                        lblEstado.setText("  Análisis completado: " + rutaFinal);
                        lblEstado.setForeground(new Color(39, 174, 96));
                    } catch (Exception ex) {
                        mostrarError("Error durante el análisis: " + ex.getMessage());
                        lblEstado.setText("  Error en el análisis.");
                        lblEstado.setForeground(new Color(231, 76, 60));
                    } finally {
                        setCursor(Cursor.getDefaultCursor());
                        btnAnalizar.setEnabled(true);
                        btnAnalizar.setText("ANALIZAR");
                    }
                }
            };

            worker.execute();

        } catch (Exception e) {
            mostrarError("Error inesperado: " + e.getMessage());
            System.err.println("Error en ejecutarAnalisis: " + e.getMessage());
            setCursor(Cursor.getDefaultCursor());
            btnAnalizar.setEnabled(true);
            btnAnalizar.setText("ANALIZAR");
        }
    }

    private void mostrarResultados(ResultadoAnalisis resultado, String textoBusqueda) {
        try {
            int total = resultado.getTotalArchivos();

            lblResTxt.setText(resultado.getConteoTxt() + " archivos");
            lblResJava.setText(resultado.getConteoJava() + " archivos");
            lblResPdf.setText(resultado.getConteoPdf() + " archivos");
            lblResOtros.setText(resultado.getConteoOtros() + " archivos");
            lblResTotal.setText("Total: " + total + " archivos");

            ArrayList<String> encontrados = resultado.getArchivosEncontrados();

            if (encontrados.isEmpty()) {
                lblInfoBusqueda.setText(
                        "Búsqueda: \"" + textoBusqueda + "\"  —  sin resultados"
                );
                areaBusqueda.setText(
                        "No se encontraron archivos que coincidan con \"" + textoBusqueda + "\"."
                );
            } else {
                lblInfoBusqueda.setText(
                        "Búsqueda: \"" + textoBusqueda + "\"  —  " + encontrados.size() + " encontrado(s)"
                );
                StringBuilder sb = new StringBuilder();
                for (String ruta : encontrados) {
                    sb.append(ruta).append("\n");
                }
                areaBusqueda.setText(sb.toString());
                areaBusqueda.setCaretPosition(0);
            }

        } catch (Exception e) {
            mostrarError("Error al mostrar resultados");
            System.err.println("Error en mostrarResultados: " + e.getMessage());
        }
    }

    private void mostrarError(String mensaje) {
        lblError.setText(mensaje);
        lblError.setForeground(new Color(231, 76, 60));
    }
}
