package validator;

import view.proveedores.ProveedorFrame;

import javax.swing.*;

public class ProveedorValidator {

    // ============================================================
    // VALIDACIÓN GENERAL DEL FORMULARIO
    // ============================================================
    public static boolean validarFormulario(ProveedorFrame vista) {

        // Código catálogo obligatorio
        String codigo = vista.getTxtCodigoCatalogo().getText();
        if (codigo.isEmpty()) {
            mostrar("El código de catálogo es obligatorio.");
            return false;
        }

        // Formato código catálogo: PROV-XXX
        if (!codigo.matches("PROV-\\d{3}")) {
            mostrar("El código de catálogo debe tener formato PROV-XXX (ej: PROV-001).");
            return false;
        }

        // Nombre representante obligatorio
        if (vista.getTxtNombreRepresentante().getText().isEmpty()) {
            mostrar("El nombre del representante es obligatorio.");
            return false;
        }

        // DNI representante (si se introduce)
        String dni = vista.getTxtDniRepresentante().getText();
        if (!dni.isEmpty() && !validarDni(dni)) {
            mostrar("El DNI del representante no es válido.");
            return false;
        }

        // Código postal (5 dígitos si se introduce)
        String cp = vista.getTxtCodigoPostal().getText();
        if (!cp.isEmpty() && !cp.matches("\\d{5}")) {
            mostrar("El código postal debe tener 5 dígitos.");
            return false;
        }

        // Teléfono (9 dígitos si se introduce)
        String telefono = vista.getTxtTelefono().getText();
        if (!telefono.isEmpty() && !telefono.matches("\\d{9}")) {
            mostrar("El teléfono debe tener 9 dígitos.");
            return false;
        }

        // Email (formato válido si se introduce)
        String email = vista.getTxtEmail().getText();
        if (!email.isEmpty() && !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            mostrar("El email no es válido.");
            return false;
        }

        // NIF empresa (formato español si se introduce)
        String nif = vista.getTxtNifEmpresa().getText();
        if (!nif.isEmpty() && !validarNif(nif)) {
            mostrar("El NIF de empresa no es válido.");
            return false;
        }

        return true;
    }

    // ============================================================
    // VALIDACIÓN DNI PROFESIONAL
    // ============================================================
    public static boolean validarDni(String dni) {
        if (!dni.matches("\\d{8}[A-Za-z]")) {
            return false;
        }

        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
        int numero = Integer.parseInt(dni.substring(0, 8));
        char letraCorrecta = letras.charAt(numero % 23);
        char letraUsuario = Character.toUpperCase(dni.charAt(8));

        return letraCorrecta == letraUsuario;
    }

    // ============================================================
    // VALIDACIÓN NIF EMPRESA (CIF/NIF español)
    // ============================================================
    public static boolean validarNif(String nif) {
        // Para simplificar, aceptamos varios formatos comunes:
        // - NIF persona física: 12345678A (igual que DNI)
        // - CIF empresa: A12345678, B12345678, etc.
        // - NIE: X1234567A, Y1234567B, Z1234567C

        nif = nif.toUpperCase();

        // Patrones básicos
        if (nif.matches("^[0-9]{8}[A-Z]$")) {
            // Es un DNI/NIF de persona física
            return validarDni(nif);
        } else if (nif.matches("^[A-Z][0-9]{7}[A-Z0-9]$")) {
            // Es un CIF de empresa (formato básico)
            return true; // Validación completa del CIF es más compleja
        } else if (nif.matches("^[XYZ][0-9]{7}[A-Z]$")) {
            // Es un NIE
            return true;
        }

        return false;
    }

    // ============================================================
    // MÉTODO AUXILIAR PARA MOSTRAR MENSAJES
    // ============================================================
    private static void mostrar(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}