package validator;

import model.entity.Albaran;
import model.entity.AlbaranLinea;

import javax.swing.*;

public class AlbaranValidator {

    public static boolean validar(Albaran a) {

        if (a.getCliente() == null) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar un cliente.");
            return false;
        }

        if (a.getLineas() == null || a.getLineas().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El albarán debe tener al menos una línea.");
            return false;
        }

        for (AlbaranLinea l : a.getLineas()) {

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
