/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gui;

import logica.ResultadoAnalisis;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class PanelResultados extends JPanel {

    private JLabel lblTotalTxt;
    private JLabel lblTotalJava;
    private JLabel lblTotalPdf;
    private JLabel lblTotalOtros;
    private JLabel lblTotalGeneral;
    private JProgressBar barTxt;
    private JProgressBar barJava;
    private JProgressBar barPdf;
    private JProgressBar barOtros;

    private JTextArea areaResultadosBusqueda;
    private JLabel lblInfoBusqueda;

    private JLabel lblRutaAnalizada;
    private JLabel lblEstado;

    public PanelResultados() {
        configurarPanel();
        crearComponentes();
        mostrarEstadoInicial();
    }

    private void configurarPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 245, 245));
        setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
    }

    private void crearComponentes() {
        JPanel panelHeader = new JPanel(new BorderLayout(5, 5));
        panelHeader.setOpaque(false);

        JLabel lblTitulo = new JLabel("Resultados del Análisis", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(new Color(44, 62, 80));
        panelHeader.add(lblTitulo, BorderLayout.NORTH);

        lblRutaAnalizada = new JLabel(" ", SwingConstants.CENTER);
        lblRutaAnalizada.setFont(new Font("Arial", Font.ITALIC, 11));
        lblRutaAnalizada.setForeground(new Color(127, 140, 141));
        panelHeader.add(lblRutaAnalizada, BorderLayout.CENTER);

        lblEstado = new JLabel("Ingrese una ruta y ejecute el análisis", SwingConstants.CENTER);
        lblEstado.setFont(new Font("Arial", Font.BOLD, 13));
        lblEstado.setForeground(new Color(127, 140, 141));
        panelHeader.add(lblEstado, BorderLayout.SOUTH);

        add(panelHeader, BorderLayout.NORTH);

        JTabbedPane pestanas = new JTabbedPane();
        pestanas.setFont(new Font("Arial", Font.BOLD, 13));
        pestanas.addTab("Conteo por Extensión", crearPanelConteo());
        pestanas.addTab("Búsqueda de Archivos", crearPanelBusqueda());

        add(pestanas, BorderLayout.CENTER);
    }

    private JPanel crearPanelConteo() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        panel.add(crearLabelExtension(".TXT", new Color(52, 152, 219)), gbc);
        barTxt = crearBarra(new Color(52, 152, 219));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(barTxt, gbc);
        lblTotalTxt = crearLabelConteo();
        gbc.gridx = 2;
        gbc.weightx = 0;
        panel.add(lblTotalTxt, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        panel.add(crearLabelExtension(".JAVA", new Color(231, 76, 60)), gbc);
        barJava = crearBarra(new Color(231, 76, 60));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(barJava, gbc);
        lblTotalJava = crearLabelConteo();
        gbc.gridx = 2;
        gbc.weightx = 0;
        panel.add(lblTotalJava, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0;
        panel.add(crearLabelExtension(".PDF", new Color(230, 126, 34)), gbc);
        barPdf = crearBarra(new Color(230, 126, 34));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(barPdf, gbc);
        lblTotalPdf = crearLabelConteo();
        gbc.gridx = 2;
        gbc.weightx = 0;
        panel.add(lblTotalPdf, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0;
        panel.add(crearLabelExtension("OTROS", new Color(149, 165, 166)), gbc);
        barOtros = crearBarra(new Color(149, 165, 166));
        gbc.gridx = 1;
        gbc.weightx = 1.0;
        panel.add(barOtros, gbc);
        lblTotalOtros = crearLabelConteo();
        gbc.gridx = 2;
        gbc.weightx = 0;
        panel.add(lblTotalOtros, gbc);

        JSeparator sep = new JSeparator();
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 3;
        gbc.insets = new Insets(15, 10, 15, 10);
        panel.add(sep, gbc);

        lblTotalGeneral = new JLabel("Total: 0 archivos", SwingConstants.CENTER);
        lblTotalGeneral.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotalGeneral.setForeground(new Color(44, 62, 80));
        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 3;
        panel.add(lblTotalGeneral, gbc);

        return panel;
    }

    private JPanel crearPanelBusqueda() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(Color.WHITE);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        lblInfoBusqueda = new JLabel("Resultados de búsqueda:", SwingConstants.LEFT);
        lblInfoBusqueda.setFont(new Font("Arial", Font.BOLD, 13));
        lblInfoBusqueda.setForeground(new Color(44, 62, 80));
        panel.add(lblInfoBusqueda, BorderLayout.NORTH);

        areaResultadosBusqueda = new JTextArea();
        areaResultadosBusqueda.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaResultadosBusqueda.setEditable(false);
        areaResultadosBusqueda.setBackground(new Color(250, 250, 250));
        areaResultadosBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaResultadosBusqueda.setText("Ejecute el análisis para ver los resultados aquí.");

        JScrollPane scroll = new JScrollPane(areaResultadosBusqueda);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JLabel crearLabelExtension(String texto, Color color) {
        JLabel lbl = new JLabel(texto);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        lbl.setForeground(color);
        lbl.setPreferredSize(new Dimension(70, 25));
        return lbl;
    }

    private JProgressBar crearBarra(Color color) {
        JProgressBar bar = new JProgressBar(0, 100);
        bar.setValue(0);
        bar.setStringPainted(false);
        bar.setForeground(color);
        bar.setBackground(new Color(236, 240, 241));
        bar.setPreferredSize(new Dimension(300, 22));
        bar.setBorder(BorderFactory.createEmptyBorder());
        return bar;
    }

    private JLabel crearLabelConteo() {
        JLabel lbl = new JLabel("0 archivos");
        lbl.setFont(new Font("Arial", Font.PLAIN, 13));
        lbl.setForeground(new Color(44, 62, 80));
        lbl.setPreferredSize(new Dimension(90, 25));
        return lbl;
    }

    private void mostrarEstadoInicial() {
        lblTotalTxt.setText("0 archivos");
        lblTotalJava.setText("0 archivos");
        lblTotalPdf.setText("0 archivos");
        lblTotalOtros.setText("0 archivos");
        lblTotalGeneral.setText("Total: 0 archivos");
        barTxt.setValue(0);
        barJava.setValue(0);
        barPdf.setValue(0);
        barOtros.setValue(0);
    }

    public void mostrarResultados(ResultadoAnalisis resultado, String ruta, String textoBusqueda) {
        try {
            lblRutaAnalizada.setText("Directorio: " + ruta);
            lblEstado.setText("Análisis completado");
            lblEstado.setForeground(new Color(39, 174, 96));

            int total = resultado.getTotalArchivos();

            lblTotalTxt.setText(resultado.getConteoTxt() + " archivos");
            lblTotalJava.setText(resultado.getConteoJava() + " archivos");
            lblTotalPdf.setText(resultado.getConteoPdf() + " archivos");
            lblTotalOtros.setText(resultado.getConteoOtros() + " archivos");
            lblTotalGeneral.setText("Total: " + total + " archivos");

            if (total > 0) {
                barTxt.setValue((resultado.getConteoTxt() * 100) / total);
                barJava.setValue((resultado.getConteoJava() * 100) / total);
                barPdf.setValue((resultado.getConteoPdf() * 100) / total);
                barOtros.setValue((resultado.getConteoOtros() * 100) / total);
            } else {
                barTxt.setValue(0);
                barJava.setValue(0);
                barPdf.setValue(0);
                barOtros.setValue(0);
            }

            ArrayList<String> encontrados = resultado.getArchivosEncontrados();
            lblInfoBusqueda.setText("Búsqueda: \"" + textoBusqueda + "\"  —  "
                    + encontrados.size() + " resultado(s)");

            if (encontrados.isEmpty()) {
                areaResultadosBusqueda.setText(
                        "No se encontraron archivos que coincidan con los criterios."
                );
            } else {
                StringBuilder sb = new StringBuilder();
                for (String rutaEncontrada : encontrados) {
                    sb.append(rutaEncontrada).append("\n");
                }
                areaResultadosBusqueda.setText(sb.toString());
                areaResultadosBusqueda.setCaretPosition(0);
            }

            revalidate();
            repaint();

        } catch (Exception e) {
            lblEstado.setText("Error al mostrar resultados");
            lblEstado.setForeground(new Color(231, 76, 60));
            System.err.println("Error en mostrarResultados: " + e.getMessage());
        }
    }
}
