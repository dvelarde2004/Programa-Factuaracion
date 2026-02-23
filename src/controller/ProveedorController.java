package controller;

import model.dao.ProveedorDAO;
import model.entity.Proveedor;
import view.proveedores.ProveedorFrame;

import javax.swing.*;
import java.util.List;

public class ProveedorController {

    private ProveedorDAO proveedorDAO;
    private ProveedorFrame vista;

    public ProveedorController(ProveedorFrame vista) {
        this.vista = vista;
        this.proveedorDAO = new ProveedorDAO();
    }

    // ============================================================
    // GUARDAR / ACTUALIZAR PROVEEDOR
    // ============================================================
    public void guardarProveedor() {
        try {
            Integer idActual = vista.getProveedorActualId();

            if (idActual == null) {
                // NUEVO PROVEEDOR
                Proveedor p = construirProveedorDesdeVista();
                proveedorDAO.save(p);

                JOptionPane.showMessageDialog(vista, "Proveedor guardado correctamente.");
                vista.limpiarFormulario();
                cargarTabla();

            } else {
                // ACTUALIZAR PROVEEDOR EXISTENTE
                Proveedor p = proveedorDAO.findById(idActual);

                if (p == null) {
                    JOptionPane.showMessageDialog(vista, "No se encontró el proveedor a actualizar.");
                    return;
                }

                actualizarProveedorDesdeVista(p);
                proveedorDAO.update(p);

                JOptionPane.showMessageDialog(vista, "Proveedor actualizado correctamente.");
                cargarTabla();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar/actualizar proveedor: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ============================================================
    // ELIMINAR PROVEEDOR
    // ============================================================
    public void eliminarProveedor() {
        try {
            Integer id = vista.getProveedorActualId();

            if (id == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un proveedor en la tabla o cárgalo con doble clic.");
                return;
            }

            Proveedor p = proveedorDAO.findById(id);

            if (p != null) {
                proveedorDAO.delete(p);
                JOptionPane.showMessageDialog(vista, "Proveedor eliminado.");
                cargarTabla();
                vista.limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el proveedor.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar proveedor: " + e.getMessage());
        }
    }

    // ============================================================
    // BUSCAR POR CÓDIGO CATÁLOGO
    // ============================================================
    public void buscarPorCodigoCatalogo() {
        String codigo = vista.getTxtBuscarCodigo().getText();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Introduce un código para buscar.");
            return;
        }

        Proveedor p = proveedorDAO.findByCodigoCatalogo(codigo);

        if (p != null) {
            vista.mostrarProveedor(p);
        } else {
            JOptionPane.showMessageDialog(vista, "No existe un proveedor con ese código.");
        }
    }

    // ============================================================
    // CARGAR TABLA
    // ============================================================
    public void cargarTabla() {
        List<Proveedor> lista = proveedorDAO.findAll();
        vista.cargarTabla(lista);
    }

    // ============================================================
    // CONSTRUIR / ACTUALIZAR PROVEEDOR DESDE LA VISTA
    // ============================================================
    private Proveedor construirProveedorDesdeVista() {
        Proveedor p = new Proveedor();
        actualizarProveedorDesdeVista(p);
        return p;
    }

    private void actualizarProveedorDesdeVista(Proveedor p) {

        p.setCodigoCatalogo(vista.getTxtCodigoCatalogo().getText());
        p.setNombreRepresentante(vista.getTxtNombreRepresentante().getText());
        p.setDniRepresentante(vista.getTxtDniRepresentante().getText());
        p.setNifEmpresa(vista.getTxtNifEmpresa().getText());
        p.setDireccion(vista.getTxtDireccion().getText());
        p.setPoblacion(vista.getTxtPoblacion().getText());
        p.setProvincia((String) vista.getComboProvincia().getSelectedItem());
        p.setCodigoPostal(vista.getTxtCodigoPostal().getText());
        p.setTelefono(vista.getTxtTelefono().getText());
        p.setEmail(vista.getTxtEmail().getText());
        p.setWeb(vista.getTxtWeb().getText());
        p.setNotas(vista.getTxtNotas().getText());
        p.setActivo(vista.getCheckActivo().isSelected());

        // ⭐ NUEVO: Guardar imagen
        p.setImagen(vista.getImagenSeleccionada());
    }
}
