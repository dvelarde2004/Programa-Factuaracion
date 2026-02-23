package view.clientes;

import controller.ClienteController;
import model.dao.ClienteDAO;
import model.entity.Cliente;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.List;

public class ClientesFrame extends JFrame {

    private String origen;
    private Integer clienteActualId = null;

    // Campos
    private StyledTextField txtNombre;
    private StyledTextField txtDni;
    private StyledTextField txtDireccion;
    private StyledTextField txtPoblacion;
    private JComboBox<String> comboProvincia;
    private StyledTextField txtCp;

    private StyledTextField txtTelefonoFijo;
    private StyledTextField txtTelefonoMovil;
    private StyledTextField txtEmail;
    private StyledTextField txtWeb;

    private JComboBox<String> comboFormaPago;
    private StyledTextField txtLimiteCredito;
    private StyledTextField txtCuentaBancaria;
    private JCheckBox checkActivo;

    private JTextArea txtObservaciones;

    // Imagen
    private JLabel lblImagenPreview;
    private StyledButton btnCargarImagen;
    private byte[] imagenSeleccionada;

    // Búsqueda
    private StyledTextField txtBuscarDni;

    // Tabla
    private StyledTable tablaClientes;
    private DefaultTableModel modeloTabla;

    // Botones
    private StyledButton btnGuardar;
    private StyledButton btnEliminar;
    private StyledButton btnBuscar;
    private StyledButton btnLimpiar;
    private StyledButton btnVolver;

    // Controller
    private ClienteController controller;

    public ClientesFrame(String origen) {
        this.origen = origen;
        this.controller = new ClienteController(this);

        inicializarCampos();
        initComponents();
        ThemeManager.get().registerFrame(this);

        controller.cargarTabla();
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

        txtNombre = crearCampoLargo();
        txtDni = crearCampoLargo();
        txtDireccion = crearCampoLargo();
        txtPoblacion = crearCampoLargo();
        txtCp = crearCampoLargo();

        comboProvincia = new JComboBox<>(new String[]{
                "Islas Baleares", "Madrid", "Barcelona", "Valencia", "Sevilla", "Málaga", "Murcia",
                "Zaragoza", "Alicante", "Cádiz", "Granada", "Toledo", "Salamanca", "Valladolid"
        });

        txtTelefonoFijo = crearCampoLargo();
        txtTelefonoMovil = crearCampoLargo();
        txtEmail = crearCampoLargo();
        txtWeb = crearCampoLargo();

        comboFormaPago = new JComboBox<>(new String[]{"CONTADO", "CREDITO"});
        txtLimiteCredito = crearCampoLargo();
        txtCuentaBancaria = crearCampoLargo();

        checkActivo = new JCheckBox();
        checkActivo.setOpaque(false);

        txtObservaciones = new JTextArea(4, 20);

        txtBuscarDni = crearCampoLargo();
    }

    // ============================================================
    // INIT COMPONENTS
    // ============================================================
    private void initComponents() {

        setTitle("Gestión de Clientes");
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

        JLabel subtitulo = new JLabel("Gestión de Clientes – Módulo de Facturación", SwingConstants.CENTER);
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
        panelSuperior.add(crearPanelDatosPersonales(), gbc);

        // Columna 2
        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        panelSuperior.add(crearPanelContactoFacturacion(), gbc);

        // Columna 3
        gbc.gridx = 2;
        gbc.gridy = 0;
        gbc.weightx = 0.33;
        panelSuperior.add(crearPanelImagen(), gbc);

        // Observaciones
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
    // PANEL DATOS PERSONALES
    // ============================================================
    private JPanel crearPanelDatosPersonales() {

        StyledPanel panel = crearPanelConTitulo("Datos Personales");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Nombre:"), gbc);
        gbc.gridx = 1;
        panel.add(txtNombre, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("DNI:"), gbc);
        gbc.gridx = 1;
        panel.add(txtDni, gbc);
        fila++;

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
        panel.add(txtCp, gbc);

        return panel;
    }

    // ============================================================
    // PANEL CONTACTO + FACTURACIÓN
    // ============================================================
    private JPanel crearPanelContactoFacturacion() {

        StyledPanel panel = crearPanelConTitulo("Contacto y Facturación");
        panel.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        int fila = 0;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Teléfono Fijo:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefonoFijo, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Teléfono Móvil:"), gbc);
        gbc.gridx = 1;
        panel.add(txtTelefonoMovil, gbc);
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
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Forma de Pago:"), gbc);
        gbc.gridx = 1;
        panel.add(comboFormaPago, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Límite Crédito:"), gbc);
        gbc.gridx = 1;
        panel.add(txtLimiteCredito, gbc);
        fila++;

        gbc.gridx = 0; gbc.gridy = fila;
        panel.add(new JLabel("Cuenta Bancaria:"), gbc);
        gbc.gridx = 1;
        panel.add(txtCuentaBancaria, gbc);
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

        StyledPanel panel = crearPanelConTitulo("Imagen del Cliente");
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
        btnBuscar = new StyledButton("Buscar DNI");
        btnLimpiar = new StyledButton("Limpiar");
        btnVolver = new StyledButton("Volver");

        btnGuardar.addActionListener(e -> controller.guardarCliente());
        btnEliminar.addActionListener(e -> controller.eliminarCliente());
        btnBuscar.addActionListener(e -> controller.buscarPorDni());
        btnLimpiar.addActionListener(e -> limpiarFormulario());

        // ⭐ ARREGLADO: VOLVER A LA PANTALLA ANTERIOR
        btnVolver.addActionListener(e -> {
            if ("buscar".equalsIgnoreCase(origen)) {
                new BuscarClienteFrame().setVisible(true);
            } else {
                new MenuGestionClientes().setVisible(true);
            }
            dispose();
        });

        botones.add(btnGuardar);
        botones.add(btnEliminar);
        botones.add(new JLabel("DNI:"));
        botones.add(txtBuscarDni);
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
                new Object[]{"ID", "Nombre", "DNI", "Población", "Provincia", "Teléfono", "Forma Pago"}, 0
        );

        tablaClientes = new StyledTable(modeloTabla);
        tablaClientes.setRowHeight(24);

        tablaClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int fila = tablaClientes.rowAtPoint(evt.getPoint());
                if (fila != -1 && evt.getClickCount() == 2) {
                    int id = (int) modeloTabla.getValueAt(fila, 0);
                    cargarClientePorId(id);
                }
            }
        });

        StyledScrollPane scroll = new StyledScrollPane(tablaClientes);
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

        txtNombre.setText("");
        txtDni.setText("");
        txtDireccion.setText("");
        txtPoblacion.setText("");
        txtCp.setText("");
        txtTelefonoFijo.setText("");
        txtTelefonoMovil.setText("");
        txtEmail.setText("");
        txtWeb.setText("");
        txtLimiteCredito.setText("");
        txtCuentaBancaria.setText("");
        txtObservaciones.setText("");
        checkActivo.setSelected(false);

        lblImagenPreview.setIcon(null);
        lblImagenPreview.setText("Sin imagen");
        imagenSeleccionada = null;

        clienteActualId = null;
    }

    public void cargarTabla(List<Cliente> lista) {
        modeloTabla.setRowCount(0);
        for (Cliente c : lista) {
            modeloTabla.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getDni(),
                    c.getPoblacion(),
                    c.getProvincia(),
                    c.getTelefonoMovil(),
                    c.getFormaPago()
            });
        }
    }

    public void cargarClientePorId(int id) {
        ClienteDAO dao = new ClienteDAO();
        Cliente c = dao.findById(id);
        if (c != null) mostrarCliente(c);
    }

    public void mostrarCliente(Cliente c) {

        clienteActualId = c.getId();

        txtNombre.setText(c.getNom());
        txtDni.setText(c.getDni());
        txtDireccion.setText(c.getDireccion());
        txtPoblacion.setText(c.getPoblacion());
        comboProvincia.setSelectedItem(c.getProvincia());
        txtCp.setText(c.getCodiPostal());
        txtTelefonoFijo.setText(c.getTelefonoFijo());
        txtTelefonoMovil.setText(c.getTelefonoMovil());
        txtEmail.setText(c.getEmail());
        txtWeb.setText(c.getWeb());
        comboFormaPago.setSelectedItem(c.getFormaPago());
        txtLimiteCredito.setText(c.getLimiteCredito() != null ? c.getLimiteCredito().toString() : "");
        txtCuentaBancaria.setText(c.getCuentaBancaria());
        checkActivo.setSelected(c.isActivo());
        txtObservaciones.setText(c.getObservaciones());

        if (c.getImagen() != null) {
            ImageIcon icon = new ImageIcon(c.getImagen());
            Image img = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);
            lblImagenPreview.setIcon(new ImageIcon(img));
            lblImagenPreview.setText("");
            imagenSeleccionada = c.getImagen();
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

        txtNombre.setEditable(false);
        txtDni.setEditable(false);        txtDireccion.setEditable(false);
        txtPoblacion.setEditable(false);
        txtCp.setEditable(false);
        txtTelefonoFijo.setEditable(false);
        txtTelefonoMovil.setEditable(false);
        txtEmail.setEditable(false);
        txtWeb.setEditable(false);
        txtLimiteCredito.setEditable(false);
        txtCuentaBancaria.setEditable(false);

        // Área de texto
        txtObservaciones.setEditable(false);

        // Combos
        comboProvincia.setEnabled(false);
        comboFormaPago.setEnabled(false);

        // Checkbox
        checkActivo.setEnabled(false);

        // Botones
        btnGuardar.setEnabled(false);
        btnEliminar.setEnabled(false);
        btnCargarImagen.setEnabled(false);
        btnLimpiar.setEnabled(false);

        // Buscar DNI sí debe funcionar
        txtBuscarDni.setEditable(true);
        btnBuscar.setEnabled(true);

        // Volver siempre activo
        btnVolver.setEnabled(true);
    }

    // ============================================================
    // GETTERS
    // ============================================================
    public StyledTextField getTxtNombre() { return txtNombre; }
    public StyledTextField getTxtDni() { return txtDni; }
    public StyledTextField getTxtDireccion() { return txtDireccion; }
    public StyledTextField getTxtPoblacion() { return txtPoblacion; }
    public JComboBox<String> getComboProvincia() { return comboProvincia; }
    public StyledTextField getTxtCp() { return txtCp; }
    public StyledTextField getTxtTelefonoFijo() { return txtTelefonoFijo; }
    public StyledTextField getTxtTelefonoMovil() { return txtTelefonoMovil; }
    public StyledTextField getTxtEmail() { return txtEmail; }
    public StyledTextField getTxtWeb() { return txtWeb; }
    public JComboBox<String> getComboFormaPago() { return comboFormaPago; }
    public StyledTextField getTxtLimiteCredito() { return txtLimiteCredito; }
    public StyledTextField getTxtCuentaBancaria() { return txtCuentaBancaria; }
    public JCheckBox getCheckActivo() { return checkActivo; }
    public JTextArea getTxtObservaciones() { return txtObservaciones; }
    public byte[] getImagenSeleccionada() { return imagenSeleccionada; }
    public Integer getClienteActualId() { return clienteActualId; }
    public StyledTextField getTxtBuscarDni() { return txtBuscarDni; }
}

