package view.theme;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import view.theme.components.StyledButton;
import view.theme.components.StyledPanel;
import view.theme.components.StyledTextField;

import javax.swing.*;
import java.awt.*;

public class SettingsFrame extends JFrame {

    private final AppSettings settings;
    private final ThemeManager theme;

    public SettingsFrame() {

        settings = new AppSettings();
        theme = ThemeManager.get();

        setTitle("Ajustes");
        setSize(600, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // PANEL PRINCIPAL
        StyledPanel main = new StyledPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));

        JScrollPane scroll = new JScrollPane(main);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(theme.colors().background());
        add(scroll, BorderLayout.CENTER);

        // ============================================================
        // TARJETA DATOS EMPRESA
        // ============================================================
        StyledPanel cardEmpresa = createCard();
        cardEmpresa.add(createTitle("Datos de la Empresa"));

        StyledTextField txtNombre    = createInput(settings.getEmpresaNombre());
        StyledTextField txtDireccion = createInput(settings.getEmpresaDireccion());
        StyledTextField txtTelefono  = createInput(settings.getEmpresaTelefono());
        StyledTextField txtEmail     = createInput(settings.getEmpresaEmail());
        StyledTextField txtCIF       = createInput(settings.getEmpresaCIF());

        cardEmpresa.add(createLabel("Nombre"));
        cardEmpresa.add(txtNombre);

        cardEmpresa.add(createLabel("Dirección"));
        cardEmpresa.add(txtDireccion);

        cardEmpresa.add(createLabel("Teléfono"));
        cardEmpresa.add(txtTelefono);

        cardEmpresa.add(createLabel("Email"));
        cardEmpresa.add(txtEmail);

        cardEmpresa.add(createLabel("CIF/NIF"));
        cardEmpresa.add(txtCIF);

        main.add(cardEmpresa);

        // ============================================================
        // TARJETA LOGO EMPRESA (CORREGIDA)
        // ============================================================
        StyledPanel cardLogo = createCard();
        cardLogo.add(createTitle("Logo de la Empresa"));

        JLabel lblPreview = new JLabel("Sin logo", SwingConstants.CENTER);
        lblPreview.setPreferredSize(new Dimension(200, 120));
        lblPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        // Mostrar logo actual si existe
        try {
            var url = getClass().getResource("/view/theme/resources/icons/logo.png");
            if (url != null) {
                ImageIcon icon = new ImageIcon(url);
                Image img = icon.getImage().getScaledInstance(200, 120, Image.SCALE_SMOOTH);
                lblPreview.setIcon(new ImageIcon(img));
                lblPreview.setText("");
            }
        } catch (Exception ignored) {}

        StyledButton btnCambiarLogo = new StyledButton("Seleccionar Logo");

        btnCambiarLogo.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File origen = chooser.getSelectedFile();
                File destino = new File("src/view/theme/resources/icons/logo.png");

                try {
                    Files.copy(
                            origen.toPath(),
                            destino.toPath(),
                            StandardCopyOption.REPLACE_EXISTING
                    );

                    ImageIcon icon = new ImageIcon(destino.getAbsolutePath());
                    Image img = icon.getImage().getScaledInstance(200, 120, Image.SCALE_SMOOTH);
                    lblPreview.setIcon(new ImageIcon(img));
                    lblPreview.setText("");

                    JOptionPane.showMessageDialog(this, "Logo actualizado correctamente.");

                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(this, "Error al copiar el logo.");
                }
            }
        });

        cardLogo.add(lblPreview);
        cardLogo.add(btnCambiarLogo);
        main.add(cardLogo);

        // ============================================================
        // TARJETA TEMA
        // ============================================================
        StyledPanel cardTema = createCard();
        cardTema.add(createTitle("Tema visual"));

        StyledButton btnColor = new StyledButton("Cambiar color primario");

        btnColor.addActionListener(e -> {
            Color nuevo = JColorChooser.showDialog(this, "Color primario", settings.getColorPrimario());
            if (nuevo != null) {
                settings.setColorPrimario(nuevo);
                theme.colors().setPrimary(nuevo);
                theme.reloadTheme();
            }
        });

        cardTema.add(btnColor);
        main.add(cardTema);

        // ============================================================
        // BOTONES INFERIORES
        // ============================================================
        StyledPanel bottom = new StyledPanel(new FlowLayout(FlowLayout.RIGHT));

        StyledButton btnCancelar = new StyledButton("Cancelar");
        StyledButton btnGuardar  = new StyledButton("Guardar cambios");

        btnGuardar.addActionListener(e -> {
            settings.setEmpresaNombre(txtNombre.getText());
            settings.setEmpresaDireccion(txtDireccion.getText());
            settings.setEmpresaTelefono(txtTelefono.getText());
            settings.setEmpresaEmail(txtEmail.getText());
            settings.setEmpresaCIF(txtCIF.getText());

            settings.save();
            theme.reloadTheme();
            dispose();
        });

        btnCancelar.addActionListener(e -> dispose());

        bottom.add(btnCancelar);
        bottom.add(btnGuardar);

        add(bottom, BorderLayout.SOUTH);

        theme.registerFrame(this);
    }

    // ============================================================
    // MÉTODOS AUXILIARES
    // ============================================================

    private StyledPanel createCard() {
        StyledPanel p = new StyledPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        return p;
    }

    private JLabel createTitle(String text) {
        JLabel lbl = new JLabel(text);
        theme.style().styleLabelTitle(lbl);
        return lbl;
    }

    private JLabel createLabel(String text) {
        JLabel lbl = new JLabel(text);
        theme.style().styleLabel(lbl);
        return lbl;
    }

    private StyledTextField createInput(String value) {
        StyledTextField txt = new StyledTextField();
        txt.setText(value);
        theme.style().styleTextField(txt);
        return txt;
    }
}
