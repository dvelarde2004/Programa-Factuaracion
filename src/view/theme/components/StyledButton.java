package view.theme.components;

import view.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;

public class StyledButton extends JButton {

    public StyledButton(String text) {
        super(text);

        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        applyStyle();

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                setBackground(ThemeManager.get().colors().getPrimary().brighter());
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                setBackground(ThemeManager.get().colors().getPrimary());
            }
        });
    }

    public void applyStyle() {
        var theme = ThemeManager.get();

        setFont(theme.fonts().button());
        setForeground(Color.WHITE);
        setBackground(theme.colors().getPrimary());
        setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
    }
}
