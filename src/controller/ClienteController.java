package controller;

import model.dao.ClienteDAO;
import model.entity.Cliente;
import view.clientes.ClientesFrame;
import validator.ClienteValidator;

import javax.swing.*;
import java.math.BigDecimal;
import java.util.List;

public class ClienteController {

    private ClienteDAO clienteDAO;
    private ClientesFrame vista;

    public ClienteController(ClientesFrame vista) {
        this.vista = vista;
        this.clienteDAO = new ClienteDAO();
    }

    // ============================================================
    // GUARDAR / ACTUALIZAR CLIENTE
    // ============================================================
    public void guardarCliente() {
        try {
            if (!ClienteValidator.validarFormulario(vista)) return;

            Integer idActual = vista.getClienteActualId();

            if (idActual == null) {
                // NUEVO CLIENTE
                Cliente c = construirClienteDesdeVista();
                clienteDAO.save(c);

                JOptionPane.showMessageDialog(vista, "Cliente guardado correctamente.");
                vista.limpiarFormulario();
                cargarTabla();

            } else {
                // ACTUALIZAR CLIENTE EXISTENTE
                Cliente c = clienteDAO.findById(idActual);

                if (c == null) {
                    JOptionPane.showMessageDialog(vista, "No se encontró el cliente a actualizar.");
                    return;
                }

                actualizarClienteDesdeVista(c);
                clienteDAO.update(c);

                JOptionPane.showMessageDialog(vista, "Cliente actualizado correctamente.");
                cargarTabla();
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al guardar/actualizar cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // ============================================================
    // ELIMINAR CLIENTE
    // ============================================================
    public void eliminarCliente() {
        try {
            Integer id = vista.getClienteActualId();

            if (id == null) {
                JOptionPane.showMessageDialog(vista, "Selecciona un cliente en la tabla o cárgalo con doble clic.");
                return;
            }

            Cliente c = clienteDAO.findById(id);

            if (c != null) {
                clienteDAO.delete(c);
                JOptionPane.showMessageDialog(vista, "Cliente eliminado.");
                cargarTabla();
                vista.limpiarFormulario();
            } else {
                JOptionPane.showMessageDialog(vista, "No se encontró el cliente.");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al eliminar cliente: " + e.getMessage());
        }
    }

    // ============================================================
    // BUSCAR POR DNI
    // ============================================================
    public void buscarPorDni() {
        String dni = vista.getTxtBuscarDni().getText();

        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Introduce un DNI para buscar.");
            return;
        }

        Cliente c = clienteDAO.findByDni(dni);

        if (c != null) {
            vista.mostrarCliente(c);
        } else {
            JOptionPane.showMessageDialog(vista, "No existe un cliente con ese DNI.");
        }
    }

    // ============================================================
    // CARGAR TABLA
    // ============================================================
    public void cargarTabla() {
        List<Cliente> lista = clienteDAO.findAll();
        vista.cargarTabla(lista);
    }

    // ============================================================
    // CONSTRUIR / ACTUALIZAR CLIENTE DESDE LA VISTA
    // ============================================================
    private Cliente construirClienteDesdeVista() {
        Cliente c = new Cliente();
        actualizarClienteDesdeVista(c);
        return c;
    }

    private void actualizarClienteDesdeVista(Cliente c) {
        c.setNom(vista.getTxtNombre().getText());
        c.setDni(vista.getTxtDni().getText());
        c.setDireccion(vista.getTxtDireccion().getText());
        c.setPoblacion(vista.getTxtPoblacion().getText());
        c.setProvincia((String) vista.getComboProvincia().getSelectedItem());
        c.setCodiPostal(vista.getTxtCp().getText());
        c.setTelefonoMovil(vista.getTxtTelefonoMovil().getText());
        c.setTelefonoFijo(vista.getTxtTelefonoFijo().getText());
        c.setEmail(vista.getTxtEmail().getText());
        c.setWeb(vista.getTxtWeb().getText());
        c.setFormaPago((String) vista.getComboFormaPago().getSelectedItem());

        if (!vista.getTxtLimiteCredito().getText().isEmpty()) {
            c.setLimiteCredito(new BigDecimal(vista.getTxtLimiteCredito().getText()));
        } else {
            c.setLimiteCredito(null);
        }

        c.setCuentaBancaria(vista.getTxtCuentaBancaria().getText());
        c.setActivo(vista.getCheckActivo().isSelected());
        c.setObservaciones(vista.getTxtObservaciones().getText());

        // ⭐ NUEVO: Guardar imagen
        c.setImagen(vista.getImagenSeleccionada());
    }
}
