package validator;

import view.clientes.ClientesFrame;

import javax.swing.*;

public class ClienteValidator {

    // ============================================================
    // VALIDACIÓN GENERAL DEL FORMULARIO
    // ============================================================
    public static boolean validarFormulario(ClientesFrame vista) {

        // Nombre obligatorio
        if (vista.getTxtNombre().getText().isEmpty()) {
            mostrar("El nombre es obligatorio.");
            return false;
        }

        // DNI obligatorio
        String dni = vista.getTxtDni().getText();
        if (dni.isEmpty()) {
            mostrar("El DNI es obligatorio.");
            return false;
        }

        // DNI válido
        if (!validarDni(dni)) {
            mostrar("El DNI no es válido.");
            return false;
        }

        // Código postal (5 dígitos)
        String cp = vista.getTxtCp().getText();
        if (!cp.matches("\\d{5}")) {
            mostrar("El código postal debe tener 5 dígitos.");
            return false;
        }

        // Teléfono móvil
        String movil = vista.getTxtTelefonoMovil().getText();
        if (!movil.isEmpty() && !movil.matches("\\d{9}")) {
            mostrar("El teléfono móvil debe tener 9 dígitos.");
            return false;
        }

        // Teléfono fijo
        String fijo = vista.getTxtTelefonoFijo().getText();
        if (!fijo.isEmpty() && !fijo.matches("\\d{9}")) {
            mostrar("El teléfono fijo debe tener 9 dígitos.");
            return false;
        }

        // Email
        String email = vista.getTxtEmail().getText();
        if (!email.isEmpty() && !email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            mostrar("El email no es válido.");
            return false;
        }

        // Forma de pago
        String formaPago = (String) vista.getComboFormaPago().getSelectedItem();
        if (formaPago.equals("CREDITO")) {
            if (vista.getTxtCuentaBancaria().getText().isEmpty()) {
                mostrar("La cuenta bancaria es obligatoria si la forma de pago es CRÉDITO.");
                return false;
            }
        }

        // Límite crédito numérico
        String limite = vista.getTxtLimiteCredito().getText();
        if (!limite.isEmpty() && !limite.matches("\\d+(\\.\\d+)?")) {
            mostrar("El límite de crédito debe ser un número válido.");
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
    // MÉTODO AUXILIAR PARA MOSTRAR MENSAJES
    // ============================================================
    private static void mostrar(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje);
    }
}
