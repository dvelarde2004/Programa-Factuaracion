package view.theme.components;

import view.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class StyledTextField extends JTextField {

    public StyledTextField() {
        super();
        applyStyle();
    }

    public StyledTextField(int columns) {
        super(columns);
        applyStyle();
    }

    public StyledTextField(String s) {
    }

    private void applyStyle() {
        var theme = ThemeManager.get();

        setFont(theme.fonts().text());                  // ← antes: normal()
        setForeground(theme.colors().text());
        setBackground(Color.WHITE);

        setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(theme.colors().borderSoft()),
                BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }
}
