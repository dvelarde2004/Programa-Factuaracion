package view.facturas;

import model.entity.Factura;
import model.entity.FacturaLinea;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FacturaFrame extends JFrame {

    private StyledTextField txtNumeroFactura;
    private StyledTextField txtCliente;
    private StyledTextField txtFecha;

    private StyledTable tablaLineas;
    private DefaultTableModel modeloLineas;

    private JLabel lblTotalBase;
    private JLabel lblTotalIva;
    private JLabel lblTotalFinal;

    private StyledButton btnVolver;

    private Factura factura;

    public FacturaFrame(Factura factura) {
        this.factura = factura;
        initComponents();
        ThemeManager.get().registerFrame(this);
        cargarFactura();
    }

    private void initComponents() {

        setTitle("Factura " + factura.getNumeroFactura());
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        add(crearCabecera(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelInferior(), BorderLayout.SOUTH);
    }

    // ============================================================
    // CABECERA (DATOS FACTURA)
    // ============================================================
    private JPanel crearCabecera() {

        StyledPanel panel = new StyledPanel(new GridLayout(3, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));

        txtNumeroFactura = new StyledTextField();
        txtNumeroFactura.setEditable(false);

        txtCliente = new StyledTextField();
        txtCliente.setEditable(false);

        txtFecha = new StyledTextField();
        txtFecha.setEditable(false);

        panel.add(new JLabel("Número Factura:"));
        panel.add(txtNumeroFactura);
        panel.add(new JLabel("Cliente:"));
        panel.add(txtCliente);
        panel.add(new JLabel("Fecha:"));
        panel.add(txtFecha);

        return panel;
    }

    // ============================================================
    // PANEL CENTRAL (TABLA)
    // ============================================================
    private JPanel crearPanelCentral() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        modeloLineas = new DefaultTableModel(
                new Object[]{"Artículo", "Descripción", "Cantidad", "Precio", "IVA", "Total"}, 0
        );

        tablaLineas = new StyledTable(modeloLineas);
        tablaLineas.setRowHeight(26);
        tablaLineas.setEnabled(false);

        StyledScrollPane scroll = new StyledScrollPane(tablaLineas);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // PANEL INFERIOR (TOTALES + BOTÓN VOLVER)
    // ============================================================
    private JPanel crearPanelInferior() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        // TOTALES
        StyledPanel panelTotales = new StyledPanel(new GridLayout(3, 2, 10, 10));
        panelTotales.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        lblTotalBase = new JLabel("0.00 €");
        lblTotalIva = new JLabel("0.00 €");
        lblTotalFinal = new JLabel("0.00 €");

        panelTotales.add(new JLabel("Base Imponible:"));
        panelTotales.add(lblTotalBase);
        panelTotales.add(new JLabel("IVA Total:"));
        panelTotales.add(lblTotalIva);
        panelTotales.add(new JLabel("Total Final:"));
        panelTotales.add(lblTotalFinal);

        // BOTÓN VOLVER
        StyledPanel panelBoton = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        btnVolver = new StyledButton("Volver");
        btnVolver.setPreferredSize(new Dimension(200, 50));

        btnVolver.addActionListener(e -> {
            new MenuGestionFacturas().setVisible(true);
            dispose();
        });

        panelBoton.add(btnVolver);

        panel.add(panelTotales, BorderLayout.NORTH);
        panel.add(panelBoton, BorderLayout.SOUTH);

        return panel;
    }

    // ============================================================
    // CARGAR DATOS DE LA FACTURA
    // ============================================================
    private void cargarFactura() {

        txtNumeroFactura.setText(factura.getNumeroFactura());
        txtCliente.setText(factura.getCliente().getNom() + " - " + factura.getCliente().getDni());
        txtFecha.setText(factura.getFecha().toString());

        modeloLineas.setRowCount(0);

        for (FacturaLinea l : factura.getLineas()) {
            modeloLineas.addRow(new Object[]{
                    l.getArticulo(),
                    l.getDescripcion(),
                    l.getCantidad(),
                    l.getPrecioUnitario(),
                    l.getIva(),
                    l.getTotalLinea()
            });
        }

        lblTotalBase.setText(String.format("%.2f €", factura.getTotalBase()));
        lblTotalIva.setText(String.format("%.2f €", factura.getTotalIva()));
        lblTotalFinal.setText(String.format("%.2f €", factura.getTotalFinal()));
    }
}
