package view.facturas;

import controller.AlbaranController;
import model.entity.Albaran;
import model.entity.AlbaranLinea;
import model.entity.Cliente;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CrearAlbaranFrame extends JFrame {

    private StyledTextField txtNumeroAlbaran;

    private StyledButton btnSeleccionarCliente;
    private StyledTextField txtClienteSeleccionado;
    private Cliente clienteSeleccionado;

    private StyledTable tablaLineas;
    private DefaultTableModel modeloLineas;

    private JLabel lblTotalBase;
    private JLabel lblTotalIva;
    private JLabel lblTotalFinal;

    private StyledButton btnGuardar;
    private StyledButton btnGenerarFactura;
    private StyledButton btnVolver;
    private StyledButton btnAgregarLinea;
    private StyledButton btnEliminarLinea;

    private AlbaranController controller;

    private Albaran albaranEditando = null;

    // ---------------------------------------------------------
    // NUEVO ALBARÁN
    // ---------------------------------------------------------
    public CrearAlbaranFrame() {
        controller = new AlbaranController(this);
        initComponents();
        ThemeManager.get().registerFrame(this);
        controller.generarNumeroAlbaran();
    }

    // ---------------------------------------------------------
    // EDITAR ALBARÁN
    // ---------------------------------------------------------
    public CrearAlbaranFrame(Albaran albaran) {
        controller = new AlbaranController(this);
        this.albaranEditando = albaran;
        initComponents();
        ThemeManager.get().registerFrame(this);
        cargarAlbaranExistente();
    }

    private void cargarAlbaranExistente() {

        txtNumeroAlbaran.setText(albaranEditando.getNumeroAlbaran());
        setClienteSeleccionado(albaranEditando.getCliente());

        DefaultTableModel modelo = getModeloLineas();
        modelo.setRowCount(0);

        for (AlbaranLinea l : albaranEditando.getLineas()) {
            modelo.addRow(new Object[]{
                    l.getArticulo(),
                    l.getDescripcion(),
                    l.getCantidad(),
                    l.getPrecioUnitario(),
                    l.getIva(),
                    l.getTotalLinea()
            });
        }

        lblTotalBase.setText(String.format("%.2f €", albaranEditando.getTotalBase()));
        lblTotalIva.setText(String.format("%.2f €", albaranEditando.getTotalIva()));
        lblTotalFinal.setText(String.format("%.2f €", albaranEditando.getTotalFinal()));
    }

    private void initComponents() {

        setTitle("Crear / Editar Albarán");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        add(crearCabecera(), BorderLayout.NORTH);
        add(crearPanelCentral(), BorderLayout.CENTER);
        add(crearPanelInferior(), BorderLayout.SOUTH);
    }

    // ============================================================
    // CABECERA
    // ============================================================
    private JPanel crearCabecera() {

        StyledPanel panel = new StyledPanel(new GridLayout(2, 2, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        txtNumeroAlbaran = new StyledTextField();
        txtNumeroAlbaran.setEditable(false);

        btnSeleccionarCliente = new StyledButton("Seleccionar Cliente");
        txtClienteSeleccionado = new StyledTextField();
        txtClienteSeleccionado.setEditable(false);

        btnSeleccionarCliente.addActionListener(e -> controller.seleccionarCliente());

        panel.add(new JLabel("Número Albarán:"));
        panel.add(txtNumeroAlbaran);
        panel.add(btnSeleccionarCliente);
        panel.add(txtClienteSeleccionado);

        return panel;
    }

    // ============================================================
    // PANEL CENTRAL (TABLA + BOTONES DE LÍNEAS)
    // ============================================================
    private JPanel crearPanelCentral() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        // TABLA
        modeloLineas = new DefaultTableModel(
                new Object[]{"Artículo", "Descripción", "Cantidad", "Precio", "IVA", "Total"}, 0
        );

        tablaLineas = new StyledTable(modeloLineas);
        tablaLineas.setRowHeight(26);

        StyledScrollPane scroll = new StyledScrollPane(tablaLineas);

        // BOTONES DE LÍNEAS
        StyledPanel panelLineas = new StyledPanel(new GridLayout(2, 1, 10, 10));
        panelLineas.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        btnAgregarLinea = new StyledButton("Añadir Línea");
        btnEliminarLinea = new StyledButton("Eliminar Línea");

        btnAgregarLinea.addActionListener(e -> controller.agregarLinea());
        btnEliminarLinea.addActionListener(e -> controller.eliminarLinea());

        panelLineas.add(btnAgregarLinea);
        panelLineas.add(btnEliminarLinea);

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(panelLineas, BorderLayout.EAST);

        return panel;
    }

    // ============================================================
    // PANEL INFERIOR (TOTALES + BOTONES)
    // ============================================================
    private JPanel crearPanelInferior() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        // TOTALES
        StyledPanel panelTotales = new StyledPanel(new GridLayout(3, 2, 10, 10));
        panelTotales.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        lblTotalBase = new JLabel("0.00 €");
        lblTotalIva = new JLabel("0.00 €");
        lblTotalFinal = new JLabel("0.00 €");

        panelTotales.add(new JLabel("Base Imponible:"));
        panelTotales.add(lblTotalBase);
        panelTotales.add(new JLabel("IVA Total:"));
        panelTotales.add(lblTotalIva);
        panelTotales.add(new JLabel("Total Final:"));
        panelTotales.add(lblTotalFinal);

        // BOTONES
        StyledPanel panelBotones = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        btnGuardar = new StyledButton("Guardar Albarán");
        btnGenerarFactura = new StyledButton("Generar Factura");
        btnVolver = new StyledButton("Volver");

        btnGuardar.addActionListener(e -> controller.guardarAlbaranYVolver());
        btnGenerarFactura.addActionListener(e -> controller.generarFactura());
        btnVolver.addActionListener(e -> controller.volverAlMenu());

        panelBotones.add(btnGuardar);
        panelBotones.add(btnGenerarFactura);
        panelBotones.add(btnVolver);

        panel.add(panelTotales, BorderLayout.NORTH);
        panel.add(panelBotones, BorderLayout.SOUTH);

        return panel;
    }

    // ============================================================
    // MODO SOLO LECTURA
    // ============================================================
    public void setModoSoloLectura() {
        txtNumeroAlbaran.setEditable(false);
        btnSeleccionarCliente.setEnabled(false);

        btnAgregarLinea.setEnabled(false);
        btnEliminarLinea.setEnabled(false);

        tablaLineas.setEnabled(false);

        btnGuardar.setEnabled(false);
        btnGenerarFactura.setEnabled(false);
    }

    // ============================================================
    // GETTERS
    // ============================================================
    public void setClienteSeleccionado(Cliente c) {
        this.clienteSeleccionado = c;
        txtClienteSeleccionado.setText(c.getNom() + " - " + c.getDni());
    }

    public Cliente getClienteSeleccionado() { return clienteSeleccionado; }
    public Albaran getAlbaranEditando() { return albaranEditando; }

    public StyledTextField getTxtNumeroAlbaran() { return txtNumeroAlbaran; }
    public DefaultTableModel getModeloLineas() { return modeloLineas; }
    public StyledTable getTablaLineas() { return tablaLineas; }
    public JLabel getLblTotalBase() { return lblTotalBase; }
    public JLabel getLblTotalIva() { return lblTotalIva; }
    public JLabel getLblTotalFinal() { return lblTotalFinal; }
}
