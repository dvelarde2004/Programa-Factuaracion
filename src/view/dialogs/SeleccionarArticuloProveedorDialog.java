package view.dialogs;

import model.dao.ArticuloDAO;
import model.entity.Articulo;
import model.entity.Proveedor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SeleccionarArticuloProveedorDialog extends JDialog {

    private JTable tabla;
    private DefaultTableModel modelo;

    private Articulo articuloSeleccionado = null;

    private ArticuloDAO articuloDAO = new ArticuloDAO();

    public SeleccionarArticuloProveedorDialog(Frame owner, Proveedor proveedor) {
        super(owner, "Catálogo de "
                + proveedor.getCodigoCatalogo()
                + " - "
                + proveedor.getNombreRepresentante(), true);
        initComponents();
        cargarArticulosProveedor(proveedor);
    }

    private void initComponents() {

        setSize(700, 450);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(
                new Object[]{"ID", "Código", "Descripción", "Precio", "IVA"}, 0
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

    private void cargarArticulosProveedor(Proveedor proveedor) {
        List<Articulo> lista = articuloDAO.buscarActivosPorProveedor(proveedor);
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
