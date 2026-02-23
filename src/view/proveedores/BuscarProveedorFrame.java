package view.proveedores;

import model.dao.ProveedorDAO;
import model.entity.Proveedor;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BuscarProveedorFrame extends JFrame {

    private StyledTextField txtBuscar;
    private StyledTable tablaResultados;
    private ProveedorDAO proveedorDAO = new ProveedorDAO();

    private StyledButton btnBuscar;
    private StyledButton btnVer;
    private StyledButton btnModificar;
    private StyledButton btnEliminar;
    private StyledButton btnVolver;

    public BuscarProveedorFrame() {
        initComponents();
        ThemeManager.get().registerFrame(this);
        cargarTodosLosProveedores();
    }

    private void initComponents() {

        setTitle("Buscar Proveedor");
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

        JLabel titulo = new JLabel("Buscar Proveedor", SwingConstants.CENTER);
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
        btnBuscar.addActionListener(e -> buscarProveedores());

        panelBusqueda.add(new JLabel("Código / Nombre / NIF:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        // TABLA
        tablaResultados = new StyledTable();
        tablaResultados.setRowHeight(24);

        tablaResultados.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {

                int fila = tablaResultados.rowAtPoint(evt.getPoint());

                if (fila != -1) {
                    tablaResultados.setRowSelectionInterval(fila, fila);
                }

                tablaResultados.setDefaultEditor(Object.class, null);

                if (evt.getClickCount() == 2) {
                    abrirProveedorSoloLectura();
                }
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tablaResultados);

        panel.add(panelBusqueda, BorderLayout.NORTH);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // BOTONES INFERIORES
    // ============================================================
    private JPanel crearPanelBotones() {

        StyledPanel panel = new StyledPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));

        btnVer = new StyledButton("Ver Ficha");
        btnModificar = new StyledButton("Modificar");
        btnEliminar = new StyledButton("Eliminar");
        btnVolver = new StyledButton("Volver");

        btnVer.addActionListener(e -> abrirProveedorSoloLectura());
        btnModificar.addActionListener(e -> abrirProveedorParaModificar());
        btnEliminar.addActionListener(e -> eliminarProveedor());
        btnVolver.addActionListener(e -> {
            new MenuGestionProveedores().setVisible(true);
            dispose();
        });

        panel.add(btnVer);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnVolver);

        return panel;
    }

    // ============================================================
    // CARGAR TODOS LOS PROVEEDORES
    // ============================================================
    private void cargarTodosLosProveedores() {

        List<Proveedor> lista = proveedorDAO.findAll();

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Código Catálogo", "Representante", "NIF Empresa", "Teléfono", "Email", "Activo"}, 0
        );

        for (Proveedor p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getCodigoCatalogo(),
                    p.getNombreRepresentante(),
                    p.getNifEmpresa(),
                    p.getTelefono(),
                    p.getEmail(),
                    p.isActivo() ? "Sí" : "No"
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // BUSCAR PROVEEDORES
    // ============================================================
    private void buscarProveedores() {

        String texto = txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            cargarTodosLosProveedores();
            return;
        }

        List<Proveedor> lista = proveedorDAO.buscarProveedores(texto);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Código Catálogo", "Representante", "NIF Empresa", "Teléfono", "Email", "Activo"}, 0
        );

        for (Proveedor p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getCodigoCatalogo(),
                    p.getNombreRepresentante(),
                    p.getNifEmpresa(),
                    p.getTelefono(),
                    p.getEmail(),
                    p.isActivo() ? "Sí" : "No"
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // VER FICHA (solo lectura)
    // ============================================================
    private void abrirProveedorSoloLectura() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ProveedorFrame frame = new ProveedorFrame("buscar");
        frame.cargarProveedorPorId(id);
        frame.setModoSoloLectura();
        frame.setVisible(true);

        dispose();
    }

    // ============================================================
    // MODIFICAR
    // ============================================================
    private void abrirProveedorParaModificar() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ProveedorFrame frame = new ProveedorFrame("buscar");
        frame.cargarProveedorPorId(id);
        frame.setVisible(true);

        dispose();
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    private void eliminarProveedor() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que deseas eliminar este proveedor?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Proveedor p = proveedorDAO.findById(id);
            proveedorDAO.delete(p);

            JOptionPane.showMessageDialog(this, "Proveedor eliminado.");
            cargarTodosLosProveedores();
        }
    }
}