package view.theme;

import view.theme.components.*;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class ThemeManager {

    private static ThemeManager instance;

    private final AppColors colors;
    private final AppFonts fonts;
    private final AppDimensions dims;
    private final AppStyle style;

    private final List<Window> registeredWindows = new ArrayList<>();

    private ThemeManager() {
        colors = new AppColors();
        fonts  = new AppFonts();
        dims   = new AppDimensions();
        style  = new AppStyle(colors, fonts, dims);
    }

    public static ThemeManager get() {
        if (instance == null) {
            instance = new ThemeManager();
        }
        return instance;
    }

    public AppColors colors() { return colors; }
    public AppFonts fonts() { return fonts; }
    public AppDimensions dims() { return dims; }
    public AppStyle style() { return style; }

    // ============================================================
    // REGISTRO DE FRAMES Y DIALOGS
    // ============================================================
    public void registerFrame(JFrame frame) {
        registerWindow(frame);
    }

    public void registerDialog(JDialog dialog) {
        registerWindow(dialog);
    }

    private void registerWindow(Window window) {
        if (!registeredWindows.contains(window)) {
            registeredWindows.add(window);
        }
        applyTheme(window);
    }

    public void unregister(Window window) {
        registeredWindows.remove(window);
    }

    // ============================================================
    // APLICAR TEMA A UNA VENTANA
    // ============================================================
    public void applyTheme(Window window) {

        if (window instanceof JFrame frame) {
            style.styleMainFrame(frame);
        }

        if (window instanceof JDialog dialog) {
            style.styleDialog(dialog);
        }

        applyThemeToComponent(window);

        SwingUtilities.updateComponentTreeUI(window);
        window.repaint();
    }

    // ============================================================
    // APLICAR TEMA A TODOS LOS COMPONENTES
    // ============================================================
    private void applyThemeToComponent(Component comp) {

        // Styled Components
        if (comp instanceof StyledPanel panel) {
            style.stylePanel(panel);
        }
        else if (comp instanceof StyledButton button) {
            style.styleButton(button);
        }
        else if (comp instanceof StyledTextField textField) {
            style.styleTextField(textField);
        }
        else if (comp instanceof StyledTable table) {
            style.styleTable(table);
        }
        else if (comp instanceof StyledScrollPane scroll) {
            style.styleScrollPane(scroll);
        }

        // Componentes Swing estándar
        else if (comp instanceof JPanel panel) {
            panel.setBackground(colors.background());
        }
        else if (comp instanceof JLabel label) {
            label.setFont(fonts.text());
            label.setForeground(colors.text());
        }
        else if (comp instanceof JButton button) {
            button.setFont(fonts.button());
            button.setBackground(colors.buttonBackground());
            button.setForeground(colors.buttonText());
        }
        else if (comp instanceof JTable table) {
            table.setFont(fonts.text());
            table.setForeground(colors.text());
            table.setBackground(colors.background());
        }
        else if (comp instanceof JScrollPane scroll) {
            scroll.getViewport().setBackground(colors.background());
        }

        // Aplicar recursivamente a los hijos
        if (comp instanceof Container container) {
            for (Component child : container.getComponents()) {
                applyThemeToComponent(child);
            }
        }
    }

    // ============================================================
    // RECARGAR TEMA EN TODAS LAS VENTANAS
    // ============================================================
    public void reloadTheme() {
        for (Window window : registeredWindows) {
            applyTheme(window);
        }
    }
}