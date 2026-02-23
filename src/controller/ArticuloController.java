package controller;

import model.dao.ArticuloDAO;
import model.dao.ProveedorDAO;
import model.entity.Articulo;
import model.entity.Proveedor;
import view.articulos.ArticuloFrame;

import javax.swing.*;
import java.math.BigDecimal;
import java.util.List;

public class ArticuloController {

    private ArticuloDAO articuloDAO;
    private ProveedorDAO proveedorDAO;
    private ArticuloFrame vista;

    public ArticuloController(ArticuloFrame vista) {
        this.vista = vista;
        this.articuloDAO = new ArticuloDAO();
        this.proveedorDAO = new ProveedorDAO();
    }

    // ============================================================
    // GUARDAR / ACTUALIZAR ARTÍCULO
    // ============================================================
    public void guardarArticulo() {
        try {
            Integer idActual = vista.getArticuloActualId();

            if (idActual == null) {
                // NUEVO ARTÍCULO
                Articulo a = construirArticuloDesdeVista();
                articuloDAO.save(a);

                JOptionPane.showMessageDialog(vista, "Artículo guardado correctamente.");
                vista.limpiarFormulario();
                cargarTabla();

            } else {
                // ACTUALIZAR ARTÍCULO EXISTENTE
                Articulo a = articuloDAO.findById(idActual);

                if (a == null) {
                    JOptionPane.showMessageDialog(vista, "No se encontró el artículo a actualizar.");
                    return;
                }

                actualizarArticuloDesdeVista(a);
                articuloDAO.update(a);

                JOptionPane.showMessageDialog(vista, "Artículo actualizado correctamente.");
                cargarTabla();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar/actualizar artículo: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ============================================================
    // ELIMINAR ARTÍCULO
    // ============================================================
    public void eliminarArticulo() {
        try {
            Integer id = vista.getArticuloActualId();

            if (id == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un artículo en la tabla o cárgalo con doble clic.");
                return;
            }

            Articulo a = articuloDAO.findById(id);

            if (a != null) {
                articuloDAO.delete(a);
                JOptionPane.showMessageDialog(vista, "Artículo eliminado.");
                cargarTabla();
                vista.limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el artículo.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar artículo: " + e.getMessage());
        }
    }

    // ============================================================
    // BUSCAR POR CÓDIGO
    // ============================================================
    public void buscarPorCodigo() {
        String codigo = vista.getTxtBuscarCodigo().getText();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Introduce un código para buscar.");
            return;
        }

        Articulo a = articuloDAO.findByCodigo(codigo);

        if (a != null) {
            vista.mostrarArticulo(a);
        } else {
            JOptionPane.showMessageDialog(vista, "No existe un artículo con ese código.");
        }
    }

    // ============================================================
    // CARGAR TABLA
    // ============================================================
    public void cargarTabla() {
        List<Articulo> lista = articuloDAO.findAll();
        vista.cargarTabla(lista);
    }

    // ============================================================
    // CARGAR PROVEEDORES EN COMBO
    // ============================================================
    public void cargarProveedoresEnCombo() {
        List<Proveedor> proveedores = proveedorDAO.findAll();
        vista.cargarProveedoresEnCombo(proveedores);
    }

    // ============================================================
    // CONSTRUIR / ACTUALIZAR ARTÍCULO DESDE LA VISTA
    // ============================================================
    private Articulo construirArticuloDesdeVista() {
        Articulo a = new Articulo();
        actualizarArticuloDesdeVista(a);
        return a;
    }

    private void actualizarArticuloDesdeVista(Articulo a) {

        a.setCodigoCatalogoProveedor(vista.getTxtCodigoCatalogoProveedor().getText());

        a.setCodigoArticulo(vista.getTxtCodigoArticulo().getText());
        a.setDescripcion(vista.getTxtDescripcion().getText());
        a.setDescripcionCorta(vista.getTxtDescripcionCorta().getText());

        // Precios
        if (!vista.getTxtPrecioCompra().getText().isEmpty()) {
            a.setPrecioCompra(new BigDecimal(vista.getTxtPrecioCompra().getText()));
        }

        if (!vista.getTxtPrecioVenta().getText().isEmpty()) {
            a.setPrecioVenta(new BigDecimal(vista.getTxtPrecioVenta().getText()));
        }

        // Stock
        a.setStockActual(parseEntero(vista.getTxtStockActual().getText()));
        a.setStockMinimo(parseEntero(vista.getTxtStockMinimo().getText()));
        a.setStockMaximo(parseEntero(vista.getTxtStockMaximo().getText()));

        // IVA
        if (!vista.getTxtIva().getText().isEmpty()) {
            a.setIvaAplicable(new BigDecimal(vista.getTxtIva().getText()));
        }

        // Unidad de medida
        a.setUnidadMedida((String) vista.getComboUnidadMedida().getSelectedItem());

        // Proveedor
        Proveedor proveedor = vista.getProveedorSeleccionado();
        a.setProveedor(proveedor);

        // Si el usuario NO ha escrito catálogo y hay proveedor, lo rellenamos automáticamente
        if (proveedor != null &&
                (a.getCodigoCatalogoProveedor() == null || a.getCodigoCatalogoProveedor().isBlank())) {

            a.setCodigoCatalogoProveedor(proveedor.getCodigoCatalogo());
        }

        // Observaciones
        a.setObservaciones(vista.getTxtObservaciones().getText());

        // Activo
        a.setActivo(vista.getCheckActivo().isSelected());

        // Imagen
        a.setImagen(vista.getImagenBytes());
    }

    // ============================================================
    // MÉTODO AUXILIAR PARA PARSEAR ENTEROS
    // ============================================================
    private Integer parseEntero(String txt) {
        try {
            return Integer.parseInt(txt);
        } catch (Exception e) {
            return 0;
        }
    }
}