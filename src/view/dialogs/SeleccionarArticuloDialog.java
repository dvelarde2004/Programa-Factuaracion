package view.dialogs;

import model.dao.ArticuloDAO;
import model.entity.Articulo;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SeleccionarArticuloDialog extends JDialog {

    private StyledTextField txtBuscar;
    private StyledTable tabla;
    private DefaultTableModel modelo;

    private Articulo articuloSeleccionado = null;

    private ArticuloDAO articuloDAO = new ArticuloDAO();

    public SeleccionarArticuloDialog(Frame owner) {
        super(owner, "Seleccionar Artículo", true);
        initComponents();
        ThemeManager.get().registerDialog(this);
        cargarArticulos("");
    }

    private void initComponents() {

        setSize(800, 500);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        add(crearPanelBusqueda(), BorderLayout.NORTH);
        add(crearPanelTabla(), BorderLayout.CENTER);
        add(crearPanelBotones(), BorderLayout.SOUTH);
    }

    // ============================================================
    // PANEL BUSQUEDA
    // ============================================================
    private JPanel crearPanelBusqueda() {

        StyledPanel panel = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));

        txtBuscar = new StyledTextField();
        txtBuscar.setPreferredSize(new Dimension(250, 32));

        StyledButton btnBuscar = new StyledButton("Buscar");
        btnBuscar.addActionListener(e -> cargarArticulos(txtBuscar.getText()));

        panel.add(new JLabel("Código o Descripción:"));
        panel.add(txtBuscar);
        panel.add(btnBuscar);

        return panel;
    }

    // ============================================================
    // TABLA
    // ============================================================
    private JPanel crearPanelTabla() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Descripción", "Precio", "IVA"}, 0
        );

        tabla = new StyledTable(modelo);
        tabla.setRowHeight(26);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setDefaultEditor(Object.class, null);

        tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int fila = tabla.rowAtPoint(evt.getPoint());
                if (fila != -1) tabla.setRowSelectionInterval(fila, fila);

                if (evt.getClickCount() == 2) seleccionar();
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tabla);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // BOTONES
    // ============================================================
    private JPanel crearPanelBotones() {

        StyledPanel panel = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        StyledButton btnAceptar = new StyledButton("Aceptar");
        StyledButton btnCancelar = new StyledButton("Cancelar");

        btnAceptar.setPreferredSize(new Dimension(150, 45));
        btnCancelar.setPreferredSize(new Dimension(150, 45));

        btnAceptar.addActionListener(e -> seleccionar());
        btnCancelar.addActionListener(e -> dispose());

        panel.add(btnAceptar);
        panel.add(btnCancelar);

        return panel;
    }

    // ============================================================
    // CARGAR ARTÍCULOS
    // ============================================================
    private void cargarArticulos(String filtro) {

        List<Articulo> lista = articuloDAO.buscarPorCodigoODescripcion(filtro);
        modelo.setRowCount(0);

        for (Articulo a : lista) {
            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getCodigoArticulo(),
                    a.getDescripcion(),
                    a.getPrecioVenta(),
                    a.getIvaAplicable()
            });
        }
    }

    // ============================================================
    // SELECCIONAR ARTÍCULO
    // ============================================================
    private void seleccionar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un artículo.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        articuloSeleccionado = articuloDAO.findById(id);

        dispose();
    }

    public Articulo getArticuloSeleccionado() {
        return articuloSeleccionado;
    }
}