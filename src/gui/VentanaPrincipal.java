package gui;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {
        configurarVentana();
        inicializarComponentes();
    }

    private void configurarVentana() {
        setTitle("Analizador de Sistema de Archivos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(700, 550));
        setLocationRelativeTo(null);
        setResizable(true);
    }

    private void inicializarComponentes() {
        PanelPrincipal panelPrincipal = new PanelPrincipal();
        add(panelPrincipal);
    }
}
