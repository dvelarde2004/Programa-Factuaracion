package view.theme.components;

import view.theme.ThemeManager;

import javax.swing.*;

public class StyledScrollPane extends JScrollPane {

    public StyledScrollPane(JComponent content) {
        super(content);
        setBorder(null);
        getViewport().setBackground(ThemeManager.get().colors().getBackground());
    }
}
