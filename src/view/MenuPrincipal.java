package view;

import view.articulos.MenuGestionArticulos;
import view.clientes.MenuGestionClientes;
import view.proveedores.MenuGestionProveedores;
import view.facturas.MenuGestionFacturas;

import view.theme.ThemeManager;
import view.theme.components.StyledPanel;

import javax.swing.*;
import java.awt.*;

public class MenuPrincipal extends JFrame {

    public MenuPrincipal() {
        initComponents();
        ThemeManager.get().registerFrame(this);
    }

    private void initComponents() {

        var theme = ThemeManager.get();

        setTitle("Menú Principal - Sistema de Facturación");
        setSize(900, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // ============================================================
        // PANEL SUPERIOR (LOGO + TÍTULO + AJUSTES)
        // ============================================================
        JPanel topBar = new JPanel(new BorderLayout());
        theme.style().stylePanel(topBar);
        topBar.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel lblLogo = new JLabel();
        lblLogo.setPreferredSize(new Dimension(140, 70));

        // Cargar logo desde resources/icons/logo.png
        try {
            var url = getClass().getResource("/view/theme/resources/icons/logo.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(140, 70, Image.SCALE_SMOOTH);
                lblLogo.setIcon(new ImageIcon(img));
            } else {
                lblLogo.setText("LOGO");
                lblLogo.setFont(theme.fonts().subtitle());
            }
        } catch (Exception ex) {
            lblLogo.setText("LOGO");
        }

        JLabel lblTitulo = new JLabel("Sistema de Facturación Empresarial", SwingConstants.CENTER);
        lblTitulo.setFont(theme.fonts().title());
        lblTitulo.setForeground(theme.colors().getTextPrimary());


        topBar.add(lblLogo, BorderLayout.WEST);
        topBar.add(lblTitulo, BorderLayout.CENTER);
        add(topBar, BorderLayout.NORTH);

        // ============================================================
        // PANEL CENTRAL (DASHBOARD)
        // ============================================================
        StyledPanel panelCentral = new StyledPanel(new BorderLayout());
        panelCentral.setLayout(new GridBagLayout());

        JPanel grid = new JPanel(new GridLayout(2, 3, 40, 40));
        grid.setOpaque(false);

        // ============================================================
        // TARJETAS CON ICONOS
        // ============================================================
        grid.add(createCard("Clientes", "/view/theme/resources/icons/clientes.png", () -> {
            new MenuGestionClientes().setVisible(true);
            dispose();
        }));

        grid.add(createCard("Proveedores", "/view/theme/resources/icons/proveedores.png", () -> {
            new MenuGestionProveedores().setVisible(true);
            dispose();
        }));

        grid.add(createCard("Artículos", "/view/theme/resources/icons/articulos.png", () -> {
            new MenuGestionArticulos().setVisible(true);
            dispose();
        }));

        grid.add(createCard("Facturación", "/view/theme/resources/icons/facturacion.png", () -> {
            new MenuGestionFacturas().setVisible(true);
            dispose();
        }));

        grid.add(createCard("Ajustes", "/view/theme/resources/icons/ajustes.png", () -> {
            new view.theme.SettingsFrame().setVisible(true);
        }));

        // Hueco vacío para centrar (2x3)
        grid.add(new JLabel(""));

        panelCentral.add(grid);
        add(panelCentral, BorderLayout.CENTER);

        // ============================================================
        // FOOTER
        // ============================================================
        JLabel footer = new JLabel("© 2026 Empresa — v1.0", SwingConstants.CENTER);
        footer.setFont(theme.fonts().small());
        footer.setForeground(theme.colors().getTextSecondary());
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));

        add(footer, BorderLayout.SOUTH);
    }

    // ============================================================
    // TARJETA TIPO DASHBOARD (250×200, con icono)
    // ============================================================
    private JPanel createCard(String titulo, String iconPath, Runnable action) {

        var theme = ThemeManager.get();

        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(250, 200));
        card.setBackground(Color.WHITE);
        card.setLayout(new BorderLayout());
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 5, 5, 5),
                BorderFactory.createLineBorder(new Color(220, 220, 220), 1)
        ));

        // ICONO
        JLabel icon = new JLabel("", SwingConstants.CENTER);
        icon.setPreferredSize(new Dimension(250, 120));

        try {
            var url = getClass().getResource(iconPath);
            if (url != null) {
                ImageIcon img = new ImageIcon(url);
                Image scaled = img.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
                icon.setIcon(new ImageIcon(scaled));
            }
        } catch (Exception ignored) {}

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(theme.fonts().subtitle());
        lblTitulo.setForeground(theme.colors().getTextPrimary());

        card.add(icon, BorderLayout.CENTER);
        card.add(lblTitulo, BorderLayout.SOUTH);

        // Hover
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                card.setBackground(new Color(245, 245, 245));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                card.setBackground(Color.WHITE);
            }
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                action.run();
            }
        });

        return card;
    }
}