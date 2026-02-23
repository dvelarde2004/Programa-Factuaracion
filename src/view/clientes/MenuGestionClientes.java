package view.clientes;

import view.MenuPrincipal;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import java.awt.*;

public class MenuGestionClientes extends JFrame {

    public MenuGestionClientes() {
        initComponents();
        ThemeManager.get().registerFrame(this);
    }

    private void initComponents() {

        setTitle("Gestión de Clientes");
        setSize(750, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        add(crearCabecera(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
    }

    // ============================================================
    // CABECERA
    // ============================================================
    private JPanel crearCabecera() {

        StyledPanel panel = new StyledPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(30, 20, 20, 20));

        JLabel titulo = new JLabel("Gestión de Clientes", SwingConstants.CENTER);
        titulo.setFont(ThemeManager.get().fonts().title());

        JLabel subtitulo = new JLabel("Módulo de CRM", SwingConstants.CENTER);
        subtitulo.setFont(ThemeManager.get().fonts().subtitle());

        StyledPanel texto = new StyledPanel(new GridLayout(2, 1));
        texto.add(titulo);
        texto.add(subtitulo);

        panel.add(texto, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // PANEL CENTRAL (BOTONES GRANDES)
    // ============================================================
    private JPanel crearPanelCentral() {

        StyledPanel panel = new StyledPanel(new GridBagLayout());

        StyledPanel panelBotones = new StyledPanel(new GridLayout(3, 1, 25, 25));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(40, 180, 40, 180));

        StyledButton btnAñadir = crearBotonGrande("Añadir Cliente");
        StyledButton btnBuscar = crearBotonGrande("Buscar Cliente");
        StyledButton btnVolver = crearBotonGrande("Volver al Menú Principal");

        // ACCIONES
        btnAñadir.addActionListener(e -> {
            new ClientesFrame("menu").setVisible(true);
            dispose();
        });

        btnBuscar.addActionListener(e -> {
            new BuscarClienteFrame().setVisible(true);
            dispose();
        });

        btnVolver.addActionListener(e -> {
            new MenuPrincipal().setVisible(true);
            dispose();
        });

        panelBotones.add(btnAñadir);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnVolver);

        panel.add(panelBotones);

        return panel;
    }

    // ============================================================
    // BOTÓN GRANDE Y BONITO
    // ============================================================
    private StyledButton crearBotonGrande(String texto) {

        StyledButton btn = new StyledButton(texto);

        btn.setFont(ThemeManager.get().fonts().button().deriveFont(22f));
        btn.setPreferredSize(new Dimension(300, 80));
        btn.setMargin(new Insets(15, 20, 15, 20));

        return btn;
    }
}