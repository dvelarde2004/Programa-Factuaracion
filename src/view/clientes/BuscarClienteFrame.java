package view.clientes;

import model.dao.ClienteDAO;
import model.entity.Cliente;

import view.theme.ThemeManager;
import view.theme.components.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BuscarClienteFrame extends JFrame {

    private StyledTextField txtBuscar;
    private StyledTable tablaResultados;
    private ClienteDAO clienteDAO = new ClienteDAO();

    private StyledButton btnBuscar;
    private StyledButton btnVer;
    private StyledButton btnModificar;
    private StyledButton btnEliminar;
    private StyledButton btnVolver;

    public BuscarClienteFrame() {
        initComponents();
        ThemeManager.get().registerFrame(this);
        cargarTodosLosClientes();
    }

    private void initComponents() {

        setTitle("Buscar Cliente");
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

        JLabel titulo = new JLabel("Buscar Cliente", SwingConstants.CENTER);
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
        btnBuscar.addActionListener(e -> buscarClientes());

        panelBusqueda.add(new JLabel("DNI / Nombre / Teléfono:"));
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
                    abrirClienteSoloLectura();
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

        btnVer.addActionListener(e -> abrirClienteSoloLectura());
        btnModificar.addActionListener(e -> abrirClienteParaModificar());
        btnEliminar.addActionListener(e -> eliminarCliente());
        btnVolver.addActionListener(e -> {
            new MenuGestionClientes().setVisible(true);
            dispose();
        });

        panel.add(btnVer);
        panel.add(btnModificar);
        panel.add(btnEliminar);
        panel.add(btnVolver);

        return panel;
    }

    // ============================================================
    // CARGAR TODOS LOS CLIENTES
    // ============================================================
    private void cargarTodosLosClientes() {

        List<Cliente> lista = clienteDAO.findAll();

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "DNI", "Teléfono", "Email"}, 0
        );

        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getDni(),
                    c.getTelefonoMovil(),
                    c.getEmail()
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // BUSCAR CLIENTES
    // ============================================================
    private void buscarClientes() {

        String texto = txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            cargarTodosLosClientes();
            return;
        }

        List<Cliente> lista = clienteDAO.buscarClientes(texto);

        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "DNI", "Teléfono", "Email"}, 0
        );

        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getDni(),
                    c.getTelefonoMovil(),
                    c.getEmail()
            });
        }

        tablaResultados.setModel(modelo);
    }

    // ============================================================
    // VER FICHA (solo lectura)
    // ============================================================
    private void abrirClienteSoloLectura() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ClientesFrame frame = new ClientesFrame("buscar");
        frame.cargarClientePorId(id);
        frame.setModoSoloLectura();
        frame.setVisible(true);

        dispose();
    }

    // ============================================================
    // MODIFICAR
    // ============================================================
    private void abrirClienteParaModificar() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        ClientesFrame frame = new ClientesFrame("buscar");
        frame.cargarClientePorId(id);
        frame.setVisible(true);

        dispose();
    }

    // ============================================================
    // ELIMINAR
    // ============================================================
    private void eliminarCliente() {

        int fila = tablaResultados.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente.");
            return;
        }

        int id = (int) tablaResultados.getValueAt(fila, 0);

        int confirm = JOptionPane.showConfirmDialog(
                this,
                "¿Seguro que deseas eliminar este cliente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            Cliente c = clienteDAO.findById(id);
            clienteDAO.delete(c);

            JOptionPane.showMessageDialog(this, "Cliente eliminado.");
            cargarTodosLosClientes();
        }
    }
}
