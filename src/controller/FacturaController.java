package controller;

import model.dao.FacturaDAO;
import model.entity.Factura;
import validator.FacturaValidator;
import view.facturas.FacturaFrame;
import view.facturas.VerFacturasFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class FacturaController {

    private VerFacturasFrame frame;
    private FacturaDAO facturaDAO = new FacturaDAO();

    public FacturaController(VerFacturasFrame frame) {
        this.frame = frame;
    }

    // ============================
    // CARGAR TODAS LAS FACTURAS
    // ============================
    public void cargarTablaFacturas() {
        List<Factura> lista = facturaDAO.findAll();
        DefaultTableModel modelo = frame.getModelo();
        modelo.setRowCount(0);

        for (Factura f : lista) {
            modelo.addRow(new Object[]{
                    f.getId(),
                    f.getNumeroFactura(),
                    f.getFecha(),
                    f.getCliente().getNom(),
                    f.getTotalFinal()
            });
        }
    }

    // ============================
    // BUSCAR FACTURAS
    // ============================
    public void buscarFacturas() {
        String texto = frame.getTxtBuscar().getText().trim();

        List<Factura> lista = facturaDAO.buscarPorClienteONumero(texto);

        DefaultTableModel modelo = frame.getModelo();
        modelo.setRowCount(0);

        for (Factura f : lista) {
            modelo.addRow(new Object[]{
                    f.getId(),
                    f.getNumeroFactura(),
                    f.getFecha(),
                    f.getCliente().getNom(),
                    f.getTotalFinal()
            });
        }
    }

    // ============================
    // VER FACTURA (SOLO LECTURA)
    // ============================
    public void verFactura() {

        JTable tabla = frame.getTabla();
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(frame, "Selecciona una factura.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        Factura f = facturaDAO.findById(id);

        if (f == null) {
            JOptionPane.showMessageDialog(frame, "No se ha encontrado la factura.");
            return;
        }

        // Validación opcional (por si se quiere asegurar integridad)
        if (!FacturaValidator.validar(f)) {
            JOptionPane.showMessageDialog(frame, "La factura contiene datos inválidos.");
            return;
        }

        new FacturaFrame(f).setVisible(true);
    }

    // ============================
    // DESCARGAR PDF
    // ============================
    public void descargarPdf() {

        JTable tabla = frame.getTabla();
        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(frame, "Selecciona una factura.");
            return;
        }

        int id = (int) tabla.getValueAt(fila, 0);
        Factura f = facturaDAO.findById(id);

        if (f == null) {
            JOptionPane.showMessageDialog(frame, "No se ha encontrado la factura.");
            return;
        }

        // Aquí iría la generación real del PDF
        JOptionPane.showMessageDialog(frame,
                "Aquí se generaría el PDF real.\n" +
                        "Factura: " + f.getNumeroFactura());
    }
}
