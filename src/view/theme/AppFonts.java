package view.theme;

import java.awt.*;

public class AppFonts {

    private final Font title;
    private final Font subtitle;
    private final Font normal;
    private final Font small;
    private final Font button;

    public AppFonts() {
        title    = new Font("Segoe UI", Font.BOLD, 26);
        subtitle = new Font("Segoe UI", Font.PLAIN, 20);
        normal   = new Font("Segoe UI", Font.PLAIN, 16);
        small    = new Font("Segoe UI", Font.PLAIN, 13);
        button   = new Font("Segoe UI", Font.BOLD, 16);
    }

    // ============================================================
    // MÉTODOS NUEVOS (compatibles con ThemeManager y AppStyle)
    // ============================================================

    public Font text() { return normal; }
    public Font title() { return title; }
    public Font subtitle() { return subtitle; }
    public Font small() { return small; }
    public Font button() { return button; }

    // ============================================================
    // MÉTODOS ANTIGUOS (compatibilidad con tu código previo)
    // ============================================================

    public Font getTitle() { return title; }
    public Font getSubtitle() { return subtitle; }
    public Font getNormal() { return normal; }
    public Font getSmall() { return small; }
    public Font getButton() { return button; }
}
