package view.facturas;

import controller.AlbaranController;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class VerAlbaranesFrame extends JFrame {

    private StyledTextField txtBuscar;
    private StyledTable tabla;
    private DefaultTableModel modelo;

    private StyledButton btnVer;
    private StyledButton btnEditar;
    private StyledButton btnVolver;
    private StyledButton btnBuscar;

    private AlbaranController controller;

    public VerAlbaranesFrame() {
        controller = new AlbaranController(this);
        initComponents();
        ThemeManager.get().registerFrame(this);
        controller.cargarTablaAlbaranes();
    }

    private void initComponents() {

        setTitle("Listado de Albaranes");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        add(crearCabecera(), BorderLayout.NORTH);
        add(crearPanelBusqueda(), BorderLayout.CENTER);
        add(crearPanelBotones(), BorderLayout.SOUTH);
    }

    // ============================================================
    // CABECERA
    // ============================================================
    private JPanel crearCabecera() {

        StyledPanel panel = new StyledPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 10));

        JLabel titulo = new JLabel("Listado de Albaranes", SwingConstants.CENTER);
        titulo.setFont(ThemeManager.get().fonts().title());

        JLabel subtitulo = new JLabel("Módulo de Facturación", SwingConstants.CENTER);
        subtitulo.setFont(ThemeManager.get().fonts().subtitle());

        StyledPanel texto = new StyledPanel(new GridLayout(2, 1));
        texto.add(titulo);
        texto.add(subtitulo);

        panel.add(texto, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // PANEL BUSQUEDA + TABLA
    // ============================================================
    private JPanel crearPanelBusqueda() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        // BUSCADOR
        StyledPanel panelBusqueda = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtBuscar = new StyledTextField();
        txtBuscar.setPreferredSize(new Dimension(300, 32));

        btnBuscar = new StyledButton("Buscar");
        btnBuscar.addActionListener(e -> controller.buscarAlbaranes());

        panelBusqueda.add(new JLabel("Cliente / Nº Albarán:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        // TABLA
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Número", "Fecha", "Cliente", "Total", "Facturado"}, 0
        );

        tabla = new StyledTable(modelo);
        tabla.setRowHeight(24);

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int fila = tabla.rowAtPoint(evt.getPoint());

                if (fila != -1) {
                    tabla.setRowSelectionInterval(fila, fila);
                }

                tabla.setDefaultEditor(Object.class, null);

                if (evt.getClickCount() == 2) {
                    controller.verAlbaran();
                }
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tabla);

        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // BOTONES INFERIORES
    // ============================================================
    private JPanel crearPanelBotones() {

        StyledPanel panel = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        btnVer = new StyledButton("Ver Albarán");
        btnEditar = new StyledButton("Editar Albarán");
        btnVolver = new StyledButton("Volver");

        btnVer.addActionListener(e -> controller.verAlbaran());
        btnEditar.addActionListener(e -> controller.editarAlbaran());

        btnVolver.addActionListener(e -> {
            new MenuGestionFacturas().setVisible(true);
            dispose();
        });

        panel.add(btnVer);
        panel.add(btnEditar);
        panel.add(btnVolver);

        return panel;
    }

    // ============================================================
    // GETTERS
    // ============================================================
    public StyledTextField getTxtBuscar() { return txtBuscar; }
    public DefaultTableModel getModelo() { return modelo; }
    public StyledTable getTabla() { return tabla; }
}