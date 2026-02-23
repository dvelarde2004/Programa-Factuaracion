package view.theme;

import java.awt.*;

public class AppColors {

    // Colores base
    private Color background        = new Color(0xE0E0E0);   // gris claro visible
    private Color panelBackground   = new Color(0xFFFFFF);   // blanco limpio
    private Color textPrimary       = new Color(0x222222);   // texto oscuro
    private Color textSecondary     = new Color(0x555555);

    // Botones
    private Color buttonBackground  = new Color(0xD0D0D0);   // gris con contraste
    private Color buttonText        = new Color(0x222222);

    // Bordes
    private Color borderSoft        = new Color(0x999999);   // borde visible

    // Tabla
    private Color tableHeaderBackground = new Color(0xCFCFCF);
    private Color tableHeaderForeground = new Color(0x222222);

    // Color primario (azul corporativo suave)
    private Color primary = new Color(0x1976D2);

    // ============================================================
    // GETTERS
    // ============================================================

    public Color background() { return background; }
    public Color panelBackground() { return panelBackground; }
    public Color text() { return textPrimary; }
    public Color textSecondary() { return textSecondary; }

    public Color buttonBackground() { return buttonBackground; }
    public Color buttonText() { return buttonText; }

    public Color border() { return borderSoft; }
    public Color borderSoft() { return borderSoft; }

    public Color tableHeaderBackground() { return tableHeaderBackground; }
    public Color tableHeaderForeground() { return tableHeaderForeground; }

    public Color primary() { return primary; }

    // ============================================================
    // SETTERS
    // ============================================================

    public void setPrimary(Color c) { this.primary = c; }
    public void setBackground(Color c) { this.background = c; }
    public void setPanelBackground(Color c) { this.panelBackground = c; }
    public void setTextPrimary(Color c) { this.textPrimary = c; }
    public void setTextSecondary(Color c) { this.textSecondary = c; }
    public void setButtonBackground(Color c) { this.buttonBackground = c; }
    public void setButtonText(Color c) { this.buttonText = c; }
    public void setBorderSoft(Color c) { this.borderSoft = c; }
    public void setTableHeaderBackground(Color c) { this.tableHeaderBackground = c; }
    public void setTableHeaderForeground(Color c) { this.tableHeaderForeground = c; }

    // ============================================================
    // GETTERS ANTIGUOS (compatibilidad)
    // ============================================================

    public Color getBackground() { return background; }
    public Color getPanelBackground() { return panelBackground; }
    public Color getTextPrimary() { return textPrimary; }
    public Color getTextSecondary() { return textSecondary; }
    public Color getButtonBackground() { return buttonBackground; }
    public Color getButtonText() { return buttonText; }
    public Color getBorderSoft() { return borderSoft; }
    public Color getPrimary() { return primary; }
    public Color getTableHeaderBackground() { return tableHeaderBackground; }
    public Color getTableHeaderForeground() { return tableHeaderForeground; }
}
