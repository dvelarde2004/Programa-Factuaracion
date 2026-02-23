package controller;

import model.dao.AlbaranDAO;
import model.dao.ArticuloDAO;
import model.dao.ClienteDAO;
import model.dao.FacturaDAO;
import model.dao.ProveedorDAO;
import model.entity.*;
import view.dialogs.SeleccionarArticuloDialog;
import view.dialogs.SeleccionarArticuloProveedorDialog;
import view.dialogs.SeleccionarClienteDialog;
import view.dialogs.SeleccionarProveedorDialog;
import view.facturas.CrearAlbaranFrame;
import view.facturas.FacturaFrame;
import view.facturas.MenuGestionFacturas;
import view.facturas.VerAlbaranesFrame;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AlbaranController {

    private CrearAlbaranFrame crearFrame;
    private VerAlbaranesFrame verFrame;

    private AlbaranDAO albaranDAO = new AlbaranDAO();
    private ClienteDAO clienteDAO = new ClienteDAO();
    private ArticuloDAO articuloDAO = new ArticuloDAO();
    private ProveedorDAO proveedorDAO = new ProveedorDAO();
    private FacturaDAO facturaDAO = new FacturaDAO();

    // Constructor para crear/editar
    public AlbaranController(CrearAlbaranFrame frame) {
        this.crearFrame = frame;
        this.verFrame = null;
    }

    // Constructor para ver listado
    public AlbaranController(VerAlbaranesFrame frame) {
        this.verFrame = frame;
        this.crearFrame = null;
    }

    // ---------------------------------------------------------
    // SELECCIONAR CLIENTE
    // ---------------------------------------------------------
    public void seleccionarCliente() {
        SeleccionarClienteDialog dialog = new SeleccionarClienteDialog(crearFrame);
        dialog.setVisible(true);

        Cliente c = dialog.getClienteSeleccionado();
        if (c != null) {
            crearFrame.setClienteSeleccionado(c);
        }
    }

    // ---------------------------------------------------------
    // GENERAR Nº ALBARÁN
    // ---------------------------------------------------------
    public void generarNumeroAlbaran() {
        if (!crearFrame.getTxtNumeroAlbaran().getText().isEmpty()) return;
        crearFrame.getTxtNumeroAlbaran().setText(albaranDAO.generarNuevoNumeroAlbaran());
    }

    // ---------------------------------------------------------
    // AÑADIR LÍNEA
    // ---------------------------------------------------------
    public void agregarLinea() {

        Object[] opciones = {"Proveedor", "Artículo"};
        int opcion = JOptionPane.showOptionDialog(
                crearFrame,
                "¿Cómo quieres seleccionar el artículo?",
                "Añadir Línea",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        Articulo articulo = null;

        if (opcion == 0) {
            SeleccionarProveedorDialog dialogProv = new SeleccionarProveedorDialog(crearFrame);
            dialogProv.setVisible(true);
            Proveedor proveedor = dialogProv.getProveedorSeleccionado();
            if (proveedor == null) return;

            SeleccionarArticuloProveedorDialog dialogArt =
                    new SeleccionarArticuloProveedorDialog(crearFrame, proveedor);
            dialogArt.setVisible(true);
            articulo = dialogArt.getArticuloSeleccionado();

        } else if (opcion == 1) {
            SeleccionarArticuloDialog dialog = new SeleccionarArticuloDialog(crearFrame);
            dialog.setVisible(true);
            articulo = dialog.getArticuloSeleccionado();
        }

        if (articulo == null) return;

        String cantidadStr = JOptionPane.showInputDialog("Cantidad:");
        if (cantidadStr == null) return;

        double cantidad = Double.parseDouble(cantidadStr);
        double precio = articulo.getPrecioVenta().doubleValue();
        double iva = articulo.getIvaAplicable().doubleValue();
        double totalLinea = cantidad * precio * (1 + iva / 100);

        crearFrame.getModeloLineas().addRow(new Object[]{
                articulo,
                articulo.getDescripcion(),
                cantidad,
                precio,
                iva,
                totalLinea
        });

        recalcularTotales();
    }

    // ---------------------------------------------------------
    // ELIMINAR LÍNEA
    // ---------------------------------------------------------
    public void eliminarLinea() {
        int fila = crearFrame.getTablaLineas().getSelectedRow();
        if (fila != -1) {
            crearFrame.getModeloLineas().removeRow(fila);
            recalcularTotales();
        }
    }

    // ---------------------------------------------------------
    // RECALCULAR TOTALES
    // ---------------------------------------------------------
    private void recalcularTotales() {

        DefaultTableModel modelo = crearFrame.getModeloLineas();

        double base = 0;
        double ivaTotal = 0;
        double total = 0;

        for (int i = 0; i < modelo.getRowCount(); i++) {

            double cantidad = (double) modelo.getValueAt(i, 2);
            double precio = (double) modelo.getValueAt(i, 3);
            double iva = (double) modelo.getValueAt(i, 4);

            double totalLinea = cantidad * precio;
            double ivaLinea = totalLinea * (iva / 100);

            base += totalLinea;
            ivaTotal += ivaLinea;
            total += totalLinea + ivaLinea;

            modelo.setValueAt(totalLinea + ivaLinea, i, 5);
        }

        crearFrame.getLblTotalBase().setText(String.format("%.2f €", base));
        crearFrame.getLblTotalIva().setText(String.format("%.2f €", ivaTotal));
        crearFrame.getLblTotalFinal().setText(String.format("%.2f €", total));
    }

    private double parseEuro(String s) {
        if (s == null) return 0.0;
        s = s.replace("€", "").trim().replace(".", "").replace(",", ".");
        if (s.isEmpty()) return 0.0;
        return Double.parseDouble(s);
    }

    // ---------------------------------------------------------
    // GUARDAR ALBARÁN
    // ---------------------------------------------------------
    public void guardarAlbaran() {

        Cliente cliente = crearFrame.getClienteSeleccionado();
        if (cliente == null) {
            JOptionPane.showMessageDialog(crearFrame, "Debes seleccionar un cliente.");
            return;
        }

        DefaultTableModel modelo = crearFrame.getModeloLineas();
        if (modelo.getRowCount() == 0) {
            JOptionPane.showMessageDialog(crearFrame, "No puedes guardar un albarán sin líneas.");
            return;
        }

        Albaran albaran = crearFrame.getAlbaranEditando() != null
                ? crearFrame.getAlbaranEditando()
                : new Albaran();

        albaran.setNumeroAlbaran(crearFrame.getTxtNumeroAlbaran().getText());
        albaran.setFecha(LocalDate.now());
        albaran.setCliente(cliente);

        List<AlbaranLinea> lineas = new ArrayList<>();

        for (int i = 0; i < modelo.getRowCount(); i++) {
            AlbaranLinea l = new AlbaranLinea();
            l.setAlbaran(albaran);
            l.setArticulo((Articulo) modelo.getValueAt(i, 0));
            l.setDescripcion((String) modelo.getValueAt(i, 1));
            l.setCantidad((double) modelo.getValueAt(i, 2));
            l.setPrecioUnitario((double) modelo.getValueAt(i, 3));
            l.setIva((double) modelo.getValueAt(i, 4));
            l.setTotalLinea((double) modelo.getValueAt(i, 5));
            lineas.add(l);
        }

        albaran.setLineas(lineas);

        albaran.setTotalBase(parseEuro(crearFrame.getLblTotalBase().getText()));
        albaran.setTotalIva(parseEuro(crearFrame.getLblTotalIva().getText()));
        albaran.setTotalFinal(parseEuro(crearFrame.getLblTotalFinal().getText()));

        albaranDAO.saveOrUpdate(albaran);

        JOptionPane.showMessageDialog(crearFrame, "Albarán guardado correctamente.");
    }

    // ---------------------------------------------------------
    // GUARDAR Y VOLVER AL MENÚ
    // ---------------------------------------------------------
    public void guardarAlbaranYVolver() {
        guardarAlbaran();
        new MenuGestionFacturas().setVisible(true);
        crearFrame.dispose();
    }

    // ---------------------------------------------------------
// GENERAR FACTURA (CORREGIDO)
// ---------------------------------------------------------
    public void generarFactura() {

        // 1. Guardar albarán antes de generar factura
        guardarAlbaran();

        // 2. Cargar albarán desde BD
        Albaran albaran = albaranDAO.findByNumero(crearFrame.getTxtNumeroAlbaran().getText());

        // 3. Crear factura
        Factura factura = new Factura();
        factura.setNumeroFactura(facturaDAO.generarNuevoNumeroFactura());
        factura.setFecha(LocalDate.now());
        factura.setCliente(albaran.getCliente());
        factura.setAlbaranOrigen(albaran);

        // 4. Copiar líneas del albarán
        List<FacturaLinea> lineasFactura = new ArrayList<>();

        for (AlbaranLinea l : albaran.getLineas()) {
            FacturaLinea fl = new FacturaLinea();
            fl.setFactura(factura);
            fl.setArticulo(l.getArticulo());
            fl.setDescripcion(l.getDescripcion());
            fl.setCantidad(l.getCantidad());
            fl.setPrecioUnitario(l.getPrecioUnitario());
            fl.setIva(l.getIva());
            fl.setTotalLinea(l.getTotalLinea());
            lineasFactura.add(fl);
        }

        factura.setLineas(lineasFactura);

        // 5. Totales
        factura.setTotalBase(albaran.getTotalBase());
        factura.setTotalIva(albaran.getTotalIva());
        factura.setTotalFinal(albaran.getTotalFinal());

        // 6. Guardar factura
        facturaDAO.saveOrUpdate(factura);

        JOptionPane.showMessageDialog(crearFrame, "Factura generada correctamente.");

        // 7. Mostrar factura generada
        new FacturaFrame(factura).setVisible(true);

        // 8. Volver al menú de facturas
        new MenuGestionFacturas().setVisible(true);

        // 9. Cerrar el frame actual
        crearFrame.dispose();
    }

    // ---------------------------------------------------------
    // VOLVER (NO GUARDA NADA)
    // ---------------------------------------------------------
    public void volverAlMenu() {
        new MenuGestionFacturas().setVisible(true);
        crearFrame.dispose();
    }

    // ---------------------------------------------------------
    // VER / EDITAR ALBARÁN
    // ---------------------------------------------------------
    public void cargarTablaAlbaranes() {
        List<Albaran> lista = albaranDAO.findAll();
        DefaultTableModel modelo = verFrame.getModelo();
        modelo.setRowCount(0);

        for (Albaran a : lista) {
            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getNumeroAlbaran(),
                    a.getFecha(),
                    a.getCliente().getNom(),
                    a.getTotalFinal(),
                    a.isFacturado() ? "Sí" : "No"
            });
        }
    }

    public void buscarAlbaranes() {
        String texto = verFrame.getTxtBuscar().getText();
        List<Albaran> lista = albaranDAO.buscarPorClienteONumero(texto);

        DefaultTableModel modelo = verFrame.getModelo();
        modelo.setRowCount(0);

        for (Albaran a : lista) {
            modelo.addRow(new Object[]{
                    a.getId(),
                    a.getNumeroAlbaran(),
                    a.getFecha(),
                    a.getCliente().getNom(),
                    a.getTotalFinal(),
                    a.isFacturado() ? "Sí" : "No"
            });
        }
    }

    public void verAlbaran() {
        abrirAlbaran(false);
    }

    public void editarAlbaran() {
        abrirAlbaran(true);
    }

    private void abrirAlbaran(boolean editable) {

        JTable tabla = verFrame.getTabla();
        int fila = tabla.getSelectedRow();
        if (fila == -1) return;

        int id = (int) tabla.getValueAt(fila, 0);
        Albaran a = albaranDAO.findById(id);

        CrearAlbaranFrame frame = new CrearAlbaranFrame(a);

        if (!editable) {
            frame.setModoSoloLectura();
        }

        frame.setVisible(true);
        verFrame.dispose();
    }
}