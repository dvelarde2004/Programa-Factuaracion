package view.articulos;

import model.dao.ArticuloDAO;
import model.entity.Articulo;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BuscarArticuloFrame extends JFrame {

    private StyledTextField txtBuscar;
    private StyledTable tablaResultados;
    private ArticuloDAO articuloDAO = new ArticuloDAO();

    private StyledButton btnBuscar;
    private StyledButton btnVer;
    private StyledButton btnModificar;
    private StyledButton btnEliminar;
    private StyledButton btnVolver;

    public BuscarArticuloFrame() {
        initComponents();
        ThemeManager.get().registerFrame(this);
        cargarTodosLosArticulos();
    }

    private void initComponents() {

        setTitle("Buscar Artículo");
        setSize(1000, 700);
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

        JLabel titulo = new JLabel("Buscar Artículo", SwingConstants.CENTER);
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
        btnBuscar.addActionListener(e -> buscarArticulos());

        panelBusqueda.add(new JLabel("Código / Nombre:"));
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
                    // ⭐ Seleccionar SIEMPRE la fila completa
                    tablaResultados.setRowSelectionInterval(fila, fila);
                }

                // ⭐ Evitar que Swing intente editar la celda
                tablaResultados.setDefaultEditor(Object.class, null);

                // ⭐ Doble clic → abrir ficha
                if (evt.getClickCount() == 2) {
                    abrirArticuloSoloLectura();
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

        btnVer.addActionListener(e -> abrirArticuloSoloLectura());
        btnModificar.addActionListener(e -> abrirArticuloParaModificar());
        btnEliminar.addActionListener(e -> eliminarArticulo());
        btnVolver.addActionListener(e -> {
            new MenuGestionArticulos().setVisible(true);
            dispose();
        });

        panel.add(btnVer);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnVolver);

        return panel;
    }

    // ============================================================
    // CARGAR TODOS LOS ARTÍCULOS
    // ============================================================
    private void cargarTodosLosArticulos() {

        List<Articulo> lista = articuloDAO.findAll();

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Descripción", "Precio Venta", "Stock", "Proveedor", "Activo"}, 0
        );

        for (Articulo a : lista) {

            String proveedorStr = (a.getProveedor() != null)
                    ? a.getProveedor().getCodigoCatalogo()
                    : "Sin proveedor";

            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getCodigoArticulo(),
                    a.getDescripcion(),
                    a.getPrecioVenta() + " €",
                    a.getStockActual(),
                    proveedorStr,
                    a.isActivo() ? "Sí" : "No"
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // BUSCAR ARTÍCULOS
    // ============================================================
    private void buscarArticulos() {

        String texto = txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            cargarTodosLosArticulos();
            return;
        }

        List<Articulo> lista = articuloDAO.buscarArticulos(texto);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Descripción", "Precio Venta", "Stock", "Proveedor", "Activo"}, 0
        );

        for (Articulo a : lista) {

            String proveedorStr = (a.getProveedor() != null)
                    ? a.getProveedor().getCodigoCatalogo()
                    : "Sin proveedor";

            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getCodigoArticulo(),
                    a.getDescripcion(),
                    a.getPrecioVenta() + " €",
                    a.getStockActual(),
                    proveedorStr,
                    a.isActivo() ? "Sí" : "No"
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // VER FICHA (solo lectura)
    // ============================================================
    private void abrirArticuloSoloLectura() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un artículo.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ArticuloFrame frame = new ArticuloFrame("buscar");
        frame.cargarArticuloPorId(id);
        frame.setModoSoloLectura();
        frame.setVisible(true);
        dispose();
    }

    // ============================================================
    // MODIFICAR
    // ============================================================
    private void abrirArticuloParaModificar() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un artículo.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ArticuloFrame frame = new ArticuloFrame("buscar");
        frame.cargarArticuloPorId(id);
        frame.setVisible(true);
        dispose();
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    private void eliminarArticulo() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un artículo.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que deseas eliminar este artículo?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Articulo a = articuloDAO.findById(id);
            articuloDAO.delete(a);

            JOptionPane.showMessageDialog(this, "Artículo eliminado.");
            cargarTodosLosArticulos();
        }
    }
}
