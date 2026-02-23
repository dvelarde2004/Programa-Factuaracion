package view.articulos;

import controller.ArticuloController;
import model.dao.ArticuloDAO;
import model.entity.Articulo;
import model.entity.Proveedor;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

public class ArticuloFrame extends JFrame {

    private String origen;
    private Integer articuloActualId = null;

    // Campos
    private StyledTextField txtCodigoCatalogoProveedor;
    private StyledTextField txtCodigoArticulo;
    private StyledTextField txtDescripcion;
    private StyledTextField txtDescripcionCorta;
    private StyledTextField txtPrecioCompra;
    private StyledTextField txtPrecioVenta;
    private StyledTextField txtStockActual;
    private StyledTextField txtStockMinimo;
    private StyledTextField txtStockMaximo;
    private StyledTextField txtIva;

    private JComboBox<String> comboUnidadMedida;
    private JComboBox<Proveedor> comboProveedor;
    private JCheckBox checkActivo;
    private JTextArea txtObservaciones;

    // Imagen
    private JLabel lblImagenPreview;
    private StyledButton btnCargarImagen;
    private byte[] imagenBytes;

    // Búsqueda
    private StyledTextField txtBuscarCodigo;

    // Tabla
    private StyledTable tablaArticulos;
    private DefaultTableModel modeloTabla;

    // Botones
    private StyledButton btnGuardar;
    private StyledButton btnEliminar;
    private StyledButton btnBuscar;
    private StyledButton btnLimpiar;
    private StyledButton btnVolver;

    // Controller
    private ArticuloController controller;

    public ArticuloFrame(String origen) {
        this.origen = origen;
        this.controller = new ArticuloController(this);

        inicializarCampos();
        initComponents();
        ThemeManager.get().registerFrame(this);

        controller.cargarTabla();
        controller.cargarProveedoresEnCombo();

        if (articuloActualId == null) {
            generarCodigoAutomatico();
        }
    }

    // ============================================================
    // INICIALIZAR CAMPOS
    // ============================================================
    private void inicializarCampos() {

        txtCodigoArticulo = new StyledTextField();
        txtDescripcion = new StyledTextField();
        txtDescripcionCorta = new StyledTextField();
        txtCodigoCatalogoProveedor = new StyledTextField();

        txtPrecioCompra = new StyledTextField();
        txtPrecioVenta = new StyledTextField();
        txtStockActual = new StyledTextField();
        txtStockMinimo = new StyledTextField();
        txtStockMaximo = new StyledTextField();
        txtIva = new StyledTextField("21.00");

        comboProveedor = new JComboBox<>();
        comboUnidadMedida = new JComboBox<>(new String[]{
                "UNIDAD", "KILO", "LITRO", "METRO", "CAJA", "PAQUETE"
        });

        checkActivo = new JCheckBox();
        checkActivo.setOpaque(false);

        txtBuscarCodigo = new StyledTextField();
        txtObservaciones = new JTextArea(4, 20);
    }

    // ============================================================
    // INIT COMPONENTS
    // ============================================================
    private void initComponents() {

        setTitle("Gestión de Artículos");
        setSize(1200, 950);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(crearCabeceraEmpresa(), BorderLayout.NORTH);
        add(crearPanelFormulario(), BorderLayout.CENTER);
        add(crearPanelTabla(), BorderLayout.SOUTH);
    }

    // ============================================================
    // CABECERA
    // ============================================================
    private JPanel crearCabeceraEmpresa() {

        StyledPanel panel = new StyledPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblLogo = new JLabel();
        lblLogo.setIcon(new ImageIcon(new BufferedImage(100, 100, BufferedImage.TYPE_INT_ARGB)));

        panel.add(lblLogo, BorderLayout.WEST);

        StyledPanel texto = new StyledPanel(new BorderLayout());

        JLabel titulo = new JLabel("NOMBRE DE LA EMPRESA S.L.", SwingConstants.CENTER);
        titulo.setFont(ThemeManager.get().fonts().title());

        JLabel subtitulo = new JLabel("Gestión de Artículos – Módulo de Facturación", SwingConstants.CENTER);
        subtitulo.setFont(ThemeManager.get().fonts().subtitle());

        texto.add(titulo, BorderLayout.NORTH);
        texto.add(subtitulo, BorderLayout.CENTER);

        panel.add(texto, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // FORMULARIO (3 COLUMNAS)
    // ============================================================
    private JPanel crearPanelFormulario() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        StyledPanel panelSuperior = new StyledPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.40;
        panelSuperior.add(crearPanelDatosPrincipales(), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.30;
        panelSuperior.add(crearPanelPreciosStock(), gbc);

        gbc.gridx = 2; gbc.gridy = 0; gbc.weightx = 0.30;
        panelSuperior.add(crearPanelImagen(), gbc);

        StyledPanel panelInferior = new StyledPanel(new BorderLayout());
        panelInferior.add(crearPanelObservaciones(), BorderLayout.CENTER);

        StyledPanel contenedor = new StyledPanel(new BorderLayout());
        contenedor.add(panelSuperior, BorderLayout.NORTH);
        contenedor.add(panelInferior, BorderLayout.CENTER);

        StyledScrollPane scroll = new StyledScrollPane(contenedor);
        scroll.setPreferredSize(new Dimension(0, 500));

        panel.add(scroll, BorderLayout.CENTER);
        panel.add(crearPanelBotones(), BorderLayout.SOUTH);

        return panel;
    }

    // ============================================================
    // DATOS PRINCIPALES
    // ============================================================
    private JPanel crearPanelDatosPrincipales() {

        StyledPanel panel = crearPanelConTitulo("Datos del Artículo");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Código Artículo:*"), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigoArticulo, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Nombre Artículo:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDescripcion, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Descripción Corta:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDescripcionCorta, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Proveedor:"), gbc);
        gbc.gridx = 1;
        panel.add(comboProveedor, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Código Catálogo Proveedor:"), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigoCatalogoProveedor, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Activo:"), gbc);
        gbc.gridx = 1;
        panel.add(checkActivo, gbc);

        return panel;
    }

    // ============================================================
    // PRECIOS Y STOCK
    // ============================================================
    private JPanel crearPanelPreciosStock() {

        StyledPanel panel = crearPanelConTitulo("Precios y Stock");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Precio Compra:"), gbc);
        gbc.gridx = 1;
        panel.add(txtPrecioCompra, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Precio Venta:*"), gbc);
        gbc.gridx = 1;
        panel.add(txtPrecioVenta, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Stock Actual:"), gbc);
        gbc.gridx = 1;
        panel.add(txtStockActual, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Stock Mínimo:"), gbc);
        gbc.gridx = 1;
        panel.add(txtStockMinimo, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Stock Máximo:"), gbc);
        gbc.gridx = 1;
        panel.add(txtStockMaximo, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("IVA (%):"), gbc);
        gbc.gridx = 1;
        panel.add(txtIva, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Unidad Medida:"), gbc);
        gbc.gridx = 1;
        panel.add(comboUnidadMedida, gbc);

        return panel;
    }

    // ============================================================
    // IMAGEN
    // ============================================================
    private JPanel crearPanelImagen() {

        StyledPanel panel = crearPanelConTitulo("Imagen del Artículo");
        panel.setLayout(new BorderLayout(15, 15));

        btnCargarImagen = new StyledButton("Cargar Imagen");
        btnCargarImagen.addActionListener(e -> cargarImagen());

        lblImagenPreview = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblImagenPreview.setPreferredSize(new Dimension(220, 220));
        lblImagenPreview.setBorder(BorderFactory.createLineBorder(ThemeManager.get().colors().getBorderSoft()));

        JPanel contenido = new JPanel(new BorderLayout());
        contenido.setOpaque(false);
        contenido.add(btnCargarImagen, BorderLayout.NORTH);
        contenido.add(lblImagenPreview, BorderLayout.CENTER);

        panel.add(contenido, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // OBSERVACIONES
    // ============================================================
    private JPanel crearPanelObservaciones() {

        StyledPanel panel = crearPanelConTitulo("Observaciones");
        panel.setLayout(new BorderLayout());

        panel.add(new StyledScrollPane(txtObservaciones), BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // BOTONES
    // ============================================================
    private JPanel crearPanelBotones() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 15));
        botones.setOpaque(false);

        btnGuardar = new StyledButton("Guardar");
        btnEliminar = new StyledButton("Eliminar");
        btnBuscar = new StyledButton("Buscar Código");
        btnLimpiar = new StyledButton("Limpiar");
        btnVolver = new StyledButton("Volver");

        btnGuardar.addActionListener(e -> controller.guardarArticulo());
        btnEliminar.addActionListener(e -> controller.eliminarArticulo());
        btnBuscar.addActionListener(e -> controller.buscarPorCodigo());
        btnLimpiar.addActionListener(e -> limpiarFormulario());
        btnVolver.addActionListener(e -> dispose());

        botones.add(btnGuardar);
        botones.add(btnEliminar);
        botones.add(new JLabel("Código:"));
        botones.add(txtBuscarCodigo);
        botones.add(btnBuscar);
        botones.add(btnLimpiar);
        botones.add(btnVolver);

        panel.add(botones, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // TABLA PROFESIONAL
    // ============================================================
    private JPanel crearPanelTabla() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Código", "Descripción", "Precio Venta", "Stock", "Proveedor", "Activo"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                return switch (columnIndex) {
                    case 0 -> Integer.class;
                    case 3 -> String.class;
                    case 4 -> Integer.class;
                    default -> String.class;
                };
            }
        };

        tablaArticulos = new StyledTable(modeloTabla);
        tablaArticulos.setRowHeight(24);

        tablaArticulos.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tablaArticulos.rowAtPoint(evt.getPoint());
                if (fila != -1 && evt.getClickCount() == 2) {
                    int id = (int) modeloTabla.getValueAt(fila, 0);
                    cargarArticuloPorId(id);
                }
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tablaArticulos);
        scroll.setPreferredSize(new Dimension(0, 250));

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    // ============================================================
    // PANEL CON TÍTULO
    // ============================================================
    private StyledPanel crearPanelConTitulo(String titulo) {

        StyledPanel panel = new StyledPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(ThemeManager.get().colors().getBorderSoft()),
                titulo,
                TitledBorder.LEFT,
                TitledBorder.TOP,
                ThemeManager.get().fonts().subtitle()
        ));

        return panel;
    }

    // ============================================================
    // MÉTODOS AUXILIARES
    // ============================================================
    private void generarCodigoAutomatico() {
        ArticuloDAO dao = new ArticuloDAO();
        txtCodigoArticulo.setText(dao.generarNuevoCodigo());
    }

    private void cargarImagen() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Seleccionar imagen del artículo");

        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileFilter() {
            @Override public boolean accept(File f) {
                if (f.isDirectory()) return true;
                String n = f.getName().toLowerCase();
                return n.endsWith(".jpg") || n.endsWith(".jpeg") || n.endsWith(".png");
            }
            @Override public String getDescription() {
                return "Imágenes (*.jpg, *.jpeg, *.png)";
            }
        });

        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = fileChooser.getSelectedFile();
                imagenBytes = java.nio.file.Files.readAllBytes(file.toPath());

                ImageIcon icon = new ImageIcon(file.getPath());
                Image scaled = icon.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);

                lblImagenPreview.setIcon(new ImageIcon(scaled));
                lblImagenPreview.setText("");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error al cargar imagen: " + e.getMessage());
            }
        }
    }

    public void cargarTabla(List<Articulo> lista) {
        modeloTabla.setRowCount(0);
        for (Articulo a : lista) {
            modeloTabla.addRow(new Object[]{
                    a.getId(),
                    a.getCodigoArticulo(),
                    a.getDescripcion(),
                    a.getPrecioVenta().toString() + " €",
                    a.getStockActual(),
                    (a.getProveedor() != null ? a.getProveedor().getCodigoCatalogo() : "Sin proveedor"),
                    a.isActivo() ? "Sí" : "No"
            });
        }
    }

    public void cargarArticuloPorId(int id) {
        ArticuloDAO dao = new ArticuloDAO();
        Articulo a = dao.findById(id);
        if (a != null) mostrarArticulo(a);
    }

    public void mostrarArticulo(Articulo a) {

        articuloActualId = a.getId();

        txtCodigoCatalogoProveedor.setText(a.getCodigoCatalogoProveedor());
        txtCodigoArticulo.setText(a.getCodigoArticulo());
        txtDescripcion.setText(a.getDescripcion());
        txtDescripcionCorta.setText(a.getDescripcionCorta());
        txtPrecioCompra.setText(a.getPrecioCompra() != null ? a.getPrecioCompra().toString() : "");
        txtPrecioVenta.setText(a.getPrecioVenta().toString());
        txtStockActual.setText(String.valueOf(a.getStockActual()));
        txtStockMinimo.setText(String.valueOf(a.getStockMinimo()));
        txtStockMaximo.setText(String.valueOf(a.getStockMaximo()));
        txtIva.setText(a.getIvaAplicable().toString());
        txtObservaciones.setText(a.getObservaciones());
        checkActivo.setSelected(a.isActivo());

        if (a.getUnidadMedida() != null) comboUnidadMedida.setSelectedItem(a.getUnidadMedida());
        if (a.getProveedor() != null) comboProveedor.setSelectedItem(a.getProveedor());

        if (a.getImagen() != null && a.getImagen().length > 0) {
            ImageIcon icon = new ImageIcon(a.getImagen());
            Image scaled = icon.getImage().getScaledInstance(220, 220, Image.SCALE_SMOOTH);
            lblImagenPreview.setIcon(new ImageIcon(scaled));
            lblImagenPreview.setText("");
            imagenBytes = a.getImagen();
        } else {
            lblImagenPreview.setText("Sin imagen");
            lblImagenPreview.setIcon(null);
            imagenBytes = null;
        }
    }

    public void limpiarFormulario() {
        generarCodigoAutomatico();
        txtCodigoCatalogoProveedor.setText("");
        txtDescripcion.setText("");
        txtDescripcionCorta.setText("");
        txtPrecioCompra.setText("");
        txtPrecioVenta.setText("");
        txtStockActual.setText("");
        txtStockMinimo.setText("");
        txtStockMaximo.setText("");
        txtIva.setText("21.00");
        txtObservaciones.setText("");
        checkActivo.setSelected(true);

        if (comboProveedor.getItemCount() > 0) {
            comboProveedor.setSelectedIndex(0);
        }

        lblImagenPreview.setText("Sin imagen");
        lblImagenPreview.setIcon(null);
        imagenBytes = null;

        articuloActualId = null;
    }

    // ============================================================
    // CARGAR PROVEEDORES EN COMBO
    // ============================================================
    public void cargarProveedoresEnCombo(List<Proveedor> proveedores) {
        comboProveedor.removeAllItems();
        comboProveedor.addItem(null); // Opción "Sin proveedor"

        if (proveedores != null) {
            for (Proveedor p : proveedores) {
                comboProveedor.addItem(p);
            }
        }
    }

    // ============================================================
    // MODO SOLO LECTURA
    // ============================================================
    public void setModoSoloLectura() {

        txtCodigoArticulo.setEditable(false);
        txtDescripcion.setEditable(false);
        txtDescripcionCorta.setEditable(false);
        txtPrecioCompra.setEditable(false);
        txtPrecioVenta.setEditable(false);
        txtStockActual.setEditable(false);
        txtStockMinimo.setEditable(false);
        txtStockMaximo.setEditable(false);
        txtIva.setEditable(false);
        txtCodigoCatalogoProveedor.setEditable(false);

        txtObservaciones.setEditable(false);

        comboUnidadMedida.setEnabled(false);
        comboProveedor.setEnabled(false);

        checkActivo.setEnabled(false);

        btnGuardar.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnCargarImagen.setEnabled(false);
        btnLimpiar.setEnabled(false);

        txtBuscarCodigo.setEditable(true);
        btnBuscar.setEnabled(true);

        btnVolver.setEnabled(true);
    }

    // ============================================================
    // GETTERS NECESARIOS PARA CONTROLLER Y VALIDATOR
    // ============================================================
    public StyledTextField getTxtCodigoCatalogoProveedor() { return txtCodigoCatalogoProveedor; }
    public StyledTextField getTxtCodigoArticulo() { return txtCodigoArticulo; }
    public StyledTextField getTxtDescripcion() { return txtDescripcion; }
    public StyledTextField getTxtDescripcionCorta() { return txtDescripcionCorta; }
    public StyledTextField getTxtPrecioCompra() { return txtPrecioCompra; }
    public StyledTextField getTxtPrecioVenta() { return txtPrecioVenta; }
    public StyledTextField getTxtStockActual() { return txtStockActual; }
    public StyledTextField getTxtStockMinimo() { return txtStockMinimo; }
    public StyledTextField getTxtStockMaximo() { return txtStockMaximo; }
    public StyledTextField getTxtIva() { return txtIva; }

    public JComboBox<String> getComboUnidadMedida() { return comboUnidadMedida; }
    public JComboBox<Proveedor> getComboProveedor() { return comboProveedor; }
    public Proveedor getProveedorSeleccionado() { return (Proveedor) comboProveedor.getSelectedItem(); }

    public JCheckBox getCheckActivo() { return checkActivo; }
    public JTextArea getTxtObservaciones() { return txtObservaciones; }

    public StyledTextField getTxtBuscarCodigo() { return txtBuscarCodigo; }

    public Integer getArticuloActualId() { return articuloActualId; }

    public byte[] getImagenBytes() { return imagenBytes; }
}
