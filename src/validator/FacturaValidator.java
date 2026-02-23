package validator;

import model.entity.Factura;
import model.entity.FacturaLinea;

import javax.swing.*;

public class FacturaValidator {

    public static boolean validar(Factura f) {

        if (f.getCliente() == null) {
            JOptionPane.showMessageDialog(null, "La factura debe tener un cliente.");
            return false;
        }

        if (f.getLineas() == null || f.getLineas().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La factura debe tener al menos una línea.");
            return false;
        }

        for (FacturaLinea l : f.getLineas()) {

            if (l.getCantidad() == null || l.getCantidad() <= 0) {
                JOptionPane.showMessageDialog(null, "La cantidad debe ser mayor que 0.");
                return false;
            }

            if (l.getPrecioUnitario() == null || l.getPrecioUnitario() < 0) {
                JOptionPane.showMessageDialog(null, "El precio unitario no puede ser negativo.");
                return false;
            }

            if (l.getIva() == null || l.getIva() < 0) {
                JOptionPane.showMessageDialog(null, "El IVA no puede ser negativo.");
                return false;
            }
        }

        return true;
    }
}
