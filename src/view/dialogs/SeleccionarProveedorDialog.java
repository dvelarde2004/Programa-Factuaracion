package view.dialogs;

import model.dao.ProveedorDAO;
import model.entity.Proveedor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SeleccionarProveedorDialog extends JDialog {

    private JTextField txtBuscar;
    private JTable tabla;
    private DefaultTableModel modelo;

    private Proveedor proveedorSeleccionado = null;

    private ProveedorDAO proveedorDAO = new ProveedorDAO();

    public SeleccionarProveedorDialog(Frame owner) {
        super(owner, "Seleccionar Proveedor", true);
        initComponents();
        cargarProveedores("");
    }

    private void initComponents() {

        setSize(700, 450);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        JPanel panelBusqueda = new JPanel(new FlowLayout());
        txtBuscar = new JTextField(20);
        JButton btnBuscar = new JButton("Buscar");

        btnBuscar.addActionListener(e -> cargarProveedores(txtBuscar.getText()));

        panelBusqueda.add(new JLabel("Buscar (Código, Nombre, DNI o NIF):"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);

        add(panelBusqueda, BorderLayout.NORTH);

        modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Representante", "NIF Empresa", "Teléfono"}, 0
        );

        tabla = new JTable(modelo);
        tabla.setRowHeight(22);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout());

        JButton btnAceptar = new JButton("Aceptar");
        JButton btnCancelar = new JButton("Cancelar");

        btnAceptar.addActionListener(e -> seleccionar());
        btnCancelar.addActionListener(e -> dispose());

        panelBotones.add(btnAceptar);
        panelBotones.add(btnCancelar);

        add(panelBotones, BorderLayout.SOUTH);
    }

    private void cargarProveedores(String filtro) {
        List<Proveedor> lista = proveedorDAO.buscarPorNombreOCif(filtro);
        modelo.setRowCount(0);

        for (Proveedor p : lista) {
            modelo.addRow(new Object[]{
                    p.getId(),
                    p.getCodigoCatalogo(),
                    p.getNombreRepresentante(),
                    p.getNifEmpresa(),
                    p.getTelefono()
            });
        }
    }

    private void seleccionar() {
        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Selecciona un proveedor.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        proveedorSeleccionado = proveedorDAO.findById(id);

        dispose();
    }

    public Proveedor getProveedorSeleccionado() {
        return proveedorSeleccionado;
    }
}
