package view.theme.components;

import view.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class StyledPanel extends JPanel {

    // Constructor por defecto
    public StyledPanel() {
        super();
        applyStyle();
    }

    // Constructor que acepta cualquier LayoutManager
    public StyledPanel(LayoutManager layout) {
        super(layout);
        applyStyle();
    }

    private void applyStyle() {
        setBackground(ThemeManager.get().colors().getPanelBackground());
    }

}
