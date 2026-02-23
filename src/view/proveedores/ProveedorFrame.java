package view.proveedores;

import controller.ProveedorController;
import model.dao.ProveedorDAO;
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

public class ProveedorFrame extends JFrame {

    private String origen;
    private Integer proveedorActualId = null;

    // Campos
    private StyledTextField txtCodigoCatalogo;
    private StyledTextField txtNombreRepresentante;
    private StyledTextField txtDniRepresentante;
    private StyledTextField txtNifEmpresa;
    private StyledTextField txtDireccion;
    private StyledTextField txtPoblacion;
    private JComboBox<String> comboProvincia;
    private StyledTextField txtCodigoPostal;
    private StyledTextField txtTelefono;
    private StyledTextField txtEmail;
    private StyledTextField txtWeb;
    private JCheckBox checkActivo;

    private JTextArea txtNotas;

    // Imagen
    private JLabel lblImagenPreview;
    private StyledButton btnCargarImagen;
    private byte[] imagenSeleccionada;

    // Búsqueda
    private StyledTextField txtBuscarCodigo;

    // Tabla
    private StyledTable tablaProveedores;
    private DefaultTableModel modeloTabla;

    // Botones
    private StyledButton btnGuardar;
    private StyledButton btnEliminar;
    private StyledButton btnBuscar;
    private StyledButton btnLimpiar;
    private StyledButton btnVolver;

    // Controller
    private ProveedorController controller;

    public ProveedorFrame(String origen) {
        this.origen = origen;
        this.controller = new ProveedorController(this);

        inicializarCampos();
        initComponents();
        ThemeManager.get().registerFrame(this);

        controller.cargarTabla();

        if (proveedorActualId == null) {
            generarCodigoAutomatico();
        }
    }

    // ============================================================
    // INICIALIZAR CAMPOS
    // ============================================================
    private StyledTextField crearCampoLargo() {
        StyledTextField campo = new StyledTextField();
        campo.setHorizontalAlignment(SwingConstants.LEFT);
        campo.setPreferredSize(new Dimension(260, 32));
        return campo;
    }

    private void inicializarCampos() {

        txtCodigoCatalogo = crearCampoLargo();
        txtCodigoCatalogo.setEditable(false); // SOLO LECTURA

        txtNombreRepresentante = crearCampoLargo();
        txtDniRepresentante = crearCampoLargo();
        txtNifEmpresa = crearCampoLargo();
        txtDireccion = crearCampoLargo();
        txtPoblacion = crearCampoLargo();
        txtCodigoPostal = crearCampoLargo();
        txtTelefono = crearCampoLargo();
        txtEmail = crearCampoLargo();
        txtWeb = crearCampoLargo();

        comboProvincia = new JComboBox<>(new String[]{
                "Islas Baleares", "Madrid", "Barcelona", "Valencia", "Sevilla", "Málaga", "Murcia",
                "Zaragoza", "Alicante", "Cádiz", "Granada", "Toledo", "Salamanca", "Valladolid"
        });

        checkActivo = new JCheckBox();
        checkActivo.setOpaque(false);

        txtNotas = new JTextArea(4, 20);

        txtBuscarCodigo = crearCampoLargo();
    }

    // ============================================================
    // GENERAR CÓDIGO AUTOMÁTICO
    // ============================================================
    private void generarCodigoAutomatico() {
        ProveedorDAO dao = new ProveedorDAO();
        String nuevoCodigo = dao.generarNuevoCodigoCatalogo();
        txtCodigoCatalogo.setText(nuevoCodigo);
    }

    // ============================================================
    // INIT COMPONENTS
    // ============================================================
    private void initComponents() {

        setTitle("Gestión de Proveedores");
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

        JLabel subtitulo = new JLabel("Gestión de Proveedores – Módulo de Facturación", SwingConstants.CENTER);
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
        gbc.weighty = 0;

        // Columna 1
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        panelSuperior.add(crearPanelDatosProveedor(), gbc);

        // Columna 2
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        panelSuperior.add(crearPanelDireccion(), gbc);

        // Columna 3
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        panelSuperior.add(crearPanelImagen(), gbc);

        // Notas
        StyledPanel panelInferior = new StyledPanel(new BorderLayout());
        panelInferior.add(crearPanelNotas(), BorderLayout.CENTER);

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
    // PANEL DATOS PROVEEDOR
    // ============================================================
    private JPanel crearPanelDatosProveedor() {

        StyledPanel panel = crearPanelConTitulo("Datos del Proveedor");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Código Catálogo:"), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigoCatalogo, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Nombre Representante:"), gbc);
        gbc.gridx = 1;
        panel.add(txtNombreRepresentante, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("DNI Representante:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDniRepresentante, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("NIF Empresa:"), gbc);
        gbc.gridx = 1;
        panel.add(txtNifEmpresa, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Teléfono:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefono, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Email:"), gbc);
        gbc.gridx = 1;
        panel.add(txtEmail, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Web:"), gbc);
        gbc.gridx = 1;
        panel.add(txtWeb, gbc);

        return panel;
    }

    // ============================================================
    // PANEL DIRECCIÓN
    // ============================================================
    private JPanel crearPanelDireccion() {

        StyledPanel panel = crearPanelConTitulo("Dirección");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Dirección:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDireccion, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Población:"), gbc);
        gbc.gridx = 1;
        panel.add(txtPoblacion, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Provincia:"), gbc);
        gbc.gridx = 1;
        panel.add(comboProvincia, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Código Postal:"), gbc);
        gbc.gridx = 1;
        panel.add(txtCodigoPostal, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Activo:"), gbc);
        gbc.gridx = 1;
        panel.add(checkActivo, gbc);

        return panel;
    }

    // ============================================================
    // PANEL IMAGEN
    // ============================================================
    private JPanel crearPanelImagen() {

        StyledPanel panel = crearPanelConTitulo("Imagen del Proveedor");
        panel.setLayout(new BorderLayout(15, 15));

        btnCargarImagen = new StyledButton("Cargar Imagen");
        btnCargarImagen.addActionListener(e -> cargarImagen());

        lblImagenPreview = new JLabel("Sin imagen", SwingConstants.CENTER);
        lblImagenPreview.setPreferredSize(new Dimension(180, 180));
        lblImagenPreview.setBorder(BorderFactory.createLineBorder(ThemeManager.get().colors().getBorderSoft()));

        StyledPanel contenido = new StyledPanel(new BorderLayout());
        contenido.add(btnCargarImagen, BorderLayout.NORTH);
        contenido.add(lblImagenPreview, BorderLayout.CENTER);

        panel.add(contenido, BorderLayout.CENTER);

        return panel;
    }

    private void cargarImagen() {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(this);

        if (result == JFileChooser.APPROVE_OPTION) {
            try {
                File file = chooser.getSelectedFile();
                imagenSeleccionada = java.nio.file.Files.readAllBytes(file.toPath());

                ImageIcon icon = new ImageIcon(imagenSeleccionada);
                Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
                lblImagenPreview.setIcon(new ImageIcon(img));
                lblImagenPreview.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error cargando imagen");
            }
        }
    }

    // ============================================================
    // PANEL NOTAS
    // ============================================================
    private JPanel crearPanelNotas() {

        StyledPanel panel = crearPanelConTitulo("Notas y Observaciones");
        panel.setLayout(new BorderLayout());

        panel.add(new StyledScrollPane(txtNotas), BorderLayout.CENTER);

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

        btnGuardar.addActionListener(e -> controller.guardarProveedor());
        btnEliminar.addActionListener(e -> controller.eliminarProveedor());
        btnBuscar.addActionListener(e -> controller.buscarPorCodigoCatalogo());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        // ⭐ ARREGLADO: VOLVER A LA PANTALLA ANTERIOR
        btnVolver.addActionListener(e -> {
            if ("buscar".equalsIgnoreCase(origen)) {
                new BuscarProveedorFrame().setVisible(true);
            } else {
                new MenuGestionProveedores().setVisible(true);
            }
            dispose();
        });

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
    // TABLA
    // ============================================================
    private JPanel crearPanelTabla() {

        StyledPanel panel = new StyledPanel(new BorderLayout());

        modeloTabla = new DefaultTableModel(
                new Object[]{"ID", "Código", "Representante", "NIF Empresa", "Teléfono", "Email", "Activo"}, 0
        );

        tablaProveedores = new StyledTable(modeloTabla);
        tablaProveedores.setRowHeight(24);

        tablaProveedores.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tablaProveedores.rowAtPoint(evt.getPoint());
                if (fila != -1 && evt.getClickCount() == 2) {
                    int id = (int) modeloTabla.getValueAt(fila, 0);
                    cargarProveedorPorId(id);
                }
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tablaProveedores);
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
    public void limpiarFormulario() {

        generarCodigoAutomatico();

        txtNombreRepresentante.setText("");
        txtDniRepresentante.setText("");
        txtNifEmpresa.setText("");
        txtDireccion.setText("");
        txtPoblacion.setText("");
        txtCodigoPostal.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtWeb.setText("");
        txtNotas.setText("");
        checkActivo.setSelected(true);

        lblImagenPreview.setIcon(null);
        lblImagenPreview.setText("Sin imagen");
        imagenSeleccionada = null;

        proveedorActualId = null;
    }

    public void cargarTabla(List<Proveedor> lista) {
        modeloTabla.setRowCount(0);
        for (Proveedor p : lista) {
            modeloTabla.addRow(new Object[]{
                    p.getId(),
                    p.getCodigoCatalogo(),
                    p.getNombreRepresentante(),
                    p.getNifEmpresa(),
                    p.getTelefono(),
                    p.getEmail(),
                    p.isActivo() ? "Sí" : "No"
            });
        }
    }

    public void cargarProveedorPorId(int id) {
        ProveedorDAO dao = new ProveedorDAO();
        Proveedor p = dao.findById(id);
        if (p != null) mostrarProveedor(p);
    }

    public void mostrarProveedor(Proveedor p) {

        proveedorActualId = p.getId();

        txtCodigoCatalogo.setText(p.getCodigoCatalogo());
        txtNombreRepresentante.setText(p.getNombreRepresentante());
        txtDniRepresentante.setText(p.getDniRepresentante());
        txtNifEmpresa.setText(p.getNifEmpresa());
        txtDireccion.setText(p.getDireccion());
        txtPoblacion.setText(p.getPoblacion());
        comboProvincia.setSelectedItem(p.getProvincia());
        txtCodigoPostal.setText(p.getCodigoPostal());
        txtTelefono.setText(p.getTelefono());
        txtEmail.setText(p.getEmail());
        txtWeb.setText(p.getWeb());
        txtNotas.setText(p.getNotas());
        checkActivo.setSelected(p.isActivo());

        if (p.getImagen() != null) {
            ImageIcon icon = new ImageIcon(p.getImagen());
            Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            lblImagenPreview.setIcon(new ImageIcon(img));
            lblImagenPreview.setText("");
            imagenSeleccionada = p.getImagen();
        } else {
            lblImagenPreview.setIcon(null);
            lblImagenPreview.setText("Sin imagen");
            imagenSeleccionada = null;
        }
    }

    // ============================================================
    // MODO SOLO LECTURA
    // ============================================================
    public void setModoSoloLectura() {

        txtCodigoCatalogo.setEditable(false);
        txtNombreRepresentante.setEditable(false);
        txtDniRepresentante.setEditable(false);
        txtNifEmpresa.setEditable(false);
        txtDireccion.setEditable(false);
        txtPoblacion.setEditable(false);
        txtCodigoPostal.setEditable(false);
        txtTelefono.setEditable(false);
        txtEmail.setEditable(false);
        txtWeb.setEditable(false);
        txtNotas.setEditable(false);

        comboProvincia.setEnabled(false);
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
    // GETTERS
    // ============================================================
    public StyledTextField getTxtCodigoCatalogo() { return txtCodigoCatalogo; }
    public StyledTextField getTxtNombreRepresentante() { return txtNombreRepresentante; }
    public StyledTextField getTxtDniRepresentante() { return txtDniRepresentante; }
    public StyledTextField getTxtNifEmpresa() { return txtNifEmpresa; }
    public StyledTextField getTxtDireccion() { return txtDireccion; }
    public StyledTextField getTxtPoblacion() { return txtPoblacion; }
    public JComboBox<String> getComboProvincia() { return comboProvincia; }
    public StyledTextField getTxtCodigoPostal() { return txtCodigoPostal; }
    public StyledTextField getTxtTelefono() { return txtTelefono; }
    public StyledTextField getTxtEmail() { return txtEmail; }
    public StyledTextField getTxtWeb() { return txtWeb; }
    public JCheckBox getCheckActivo() { return checkActivo; }
    public JTextArea getTxtNotas() { return txtNotas; }
    public StyledTextField getTxtBuscarCodigo() { return txtBuscarCodigo; }
    public Integer getProveedorActualId() { return proveedorActualId; }
    public byte[] getImagenSeleccionada() { return imagenSeleccionada; }
}
