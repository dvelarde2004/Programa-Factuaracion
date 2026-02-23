package view.dialogs;

import model.dao.ClienteDAO;
import model.entity.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SeleccionarClienteDialog extends JDialog {

    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;

    private Cliente clienteSeleccionado = null;

    private ClienteDAO clienteDAO = new ClienteDAO();

    public SeleccionarClienteDialog(Frame owner) {
        super(owner, "Seleccionar Cliente", true);
        initComponents();
        cargarClientes("");
    }

    private void initComponents() {

        setSize(600, 400);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        // PANEL BUSQUEDA
        JPanel panelBusqueda = new JPanel(new FlowLayout());
        txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar");

        btnBuscar.addActionListener(e -> cargarClientes(txtBuscar.getText()));

        panelBusqueda.add(new JLabel("Buscar (Nombre o DNI):"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        add(panelBusqueda, BorderLayout.NORTH);

        // TABLA
        modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "DNI", "Teléfono"}, 0
        );

        tabla = new JTable(modelo);
        tabla.setRowHeight(22);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");

        btnAceptar.addActionListener(e -> seleccionar());
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarClientes(String filtro) {
        List<Cliente> lista = clienteDAO.buscarPorNombreODni(filtro);
        modelo.setRowCount(0);

        for (Cliente c : lista) {
            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNom(),
                    c.getDni(),
                    c.getTelefonoMovil()
            });
        }
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        clienteSeleccionado = clienteDAO.findById(id);

        dispose();
    }

    public Cliente getClienteSeleccionado() {
        return clienteSeleccionado;
    }
}
