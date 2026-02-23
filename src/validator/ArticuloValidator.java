package validator;

import view.articulos.ArticuloFrame;
import view.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class ArticuloValidator {

    // ============================================================
    // VALIDACIÓN GENERAL DEL FORMULARIO
    // ============================================================
    public static boolean validarFormulario(ArticuloFrame vista) {

        limpiarErrores(vista);

        // ------------------------------
        // Código artículo
        // ------------------------------
        String codigo = vista.getTxtCodigoArticulo().getText().trim();
        if (codigo.isEmpty()) {
            marcarError(vista.getTxtCodigoArticulo(), "El código de artículo es obligatorio.");
            return false;
        }

        if (!codigo.matches("ART-\\d{3}")) {
            marcarError(vista.getTxtCodigoArticulo(), "El código debe tener formato ART-XXX (ej: ART-001).");
            return false;
        }

        // ------------------------------
        // Descripción
        // ------------------------------
        if (vista.getTxtDescripcion().getText().trim().isEmpty()) {
            marcarError(vista.getTxtDescripcion(), "La descripción es obligatoria.");
            return false;
        }

        // ------------------------------
        // Precio venta
        // ------------------------------
        String precioVenta = vista.getTxtPrecioVenta().getText().trim();
        if (precioVenta.isEmpty()) {
            marcarError(vista.getTxtPrecioVenta(), "El precio de venta es obligatorio.");
            return false;
        }

        if (!esDecimal(precioVenta)) {
            marcarError(vista.getTxtPrecioVenta(), "El precio de venta debe ser un número válido.");
            return false;
        }

        // ------------------------------
        // Precio compra
        // ------------------------------
        String precioCompra = vista.getTxtPrecioCompra().getText().trim();
        if (!precioCompra.isEmpty() && !esDecimal(precioCompra)) {
            marcarError(vista.getTxtPrecioCompra(), "El precio de compra debe ser un número válido.");
            return false;
        }

        // ------------------------------
        // Stock actual
        // ------------------------------
        String stockActual = vista.getTxtStockActual().getText().trim();
        if (!stockActual.isEmpty() && !esEntero(stockActual)) {
            marcarError(vista.getTxtStockActual(), "El stock actual debe ser un número entero.");
            return false;
        }

        // ------------------------------
        // Stock mínimo
        // ------------------------------
        String stockMinimo = vista.getTxtStockMinimo().getText().trim();
        if (!stockMinimo.isEmpty() && !esEntero(stockMinimo)) {
            marcarError(vista.getTxtStockMinimo(), "El stock mínimo debe ser un número entero.");
            return false;
        }

        // ------------------------------
        // Stock máximo
        // ------------------------------
        String stockMaximo = vista.getTxtStockMaximo().getText().trim();
        if (!stockMaximo.isEmpty() && !esEntero(stockMaximo)) {
            marcarError(vista.getTxtStockMaximo(), "El stock máximo debe ser un número entero.");
            return false;
        }

        // ------------------------------
        // Validación stock mínimo <= máximo
        // ------------------------------
        if (!stockMinimo.isEmpty() && !stockMaximo.isEmpty()) {
            int min = Integer.parseInt(stockMinimo);
            int max = Integer.parseInt(stockMaximo);

            if (min > max) {
                marcarError(vista.getTxtStockMinimo(),
                        "El stock mínimo no puede ser mayor que el stock máximo.");
                marcarError(vista.getTxtStockMaximo(), null);
                return false;
            }
        }

        // ------------------------------
        // IVA
        // ------------------------------
        String iva = vista.getTxtIva().getText().trim();
        if (!iva.isEmpty() && !esDecimal(iva)) {
            marcarError(vista.getTxtIva(), "El IVA debe ser un número válido (ej: 21.00).");
            return false;
        }

        return true;
    }

    // ============================================================
    // MÉTODOS AUXILIARES
    // ============================================================

    private static boolean esEntero(String s) {
        return s.matches("\\d+");
    }

    private static boolean esDecimal(String s) {
        return s.matches("\\d+(\\.\\d+)?");
    }

    private static void marcarError(JComponent campo, String mensaje) {
        campo.setBorder(BorderFactory.createLineBorder(Color.RED, 2));

        if (mensaje != null) {
            JOptionPane.showMessageDialog(null, mensaje, "Error de validación", JOptionPane.ERROR_MESSAGE);
        }
    }

    private static void limpiarErrores(ArticuloFrame vista) {
        resetear(vista.getTxtCodigoArticulo());
        resetear(vista.getTxtDescripcion());
        resetear(vista.getTxtDescripcionCorta());
        resetear(vista.getTxtPrecioCompra());
        resetear(vista.getTxtPrecioVenta());
        resetear(vista.getTxtStockActual());
        resetear(vista.getTxtStockMinimo());
        resetear(vista.getTxtStockMaximo());
        resetear(vista.getTxtIva());
    }

    private static void resetear(JComponent campo) {
        campo.setBorder(BorderFactory.createLineBorder(
                ThemeManager.get().colors().borderSoft(), 1
        ));
    }
}
