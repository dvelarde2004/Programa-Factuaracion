package view.theme;

import view.theme.components.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class AppStyle {

    private final AppColors colors;
    private final AppFonts fonts;
    private final AppDimensions dims;

    public AppStyle(AppColors colors, AppFonts fonts, AppDimensions dims) {
        this.colors = colors;
        this.fonts  = fonts;
        this.dims   = dims;
    }

    // ============================================================
    // FRAMES
    // ============================================================
    public void styleMainFrame(JFrame frame) {
        frame.getContentPane().setBackground(colors.background());
    }

    // ============================================================
    // DIALOGS
    // ============================================================
    public void styleDialog(JDialog dialog) {
        dialog.getContentPane().setBackground(colors.background());
        dialog.setFont(fonts.text());

        dialog.getRootPane().setBorder(
                BorderFactory.createLineBorder(colors.borderSoft(), 1)
        );

        dialog.getRootPane().setBorder(
                new EmptyBorder(10, 10, 10, 10)
        );
    }

    // ============================================================
    // STYLED COMPONENTS
    // ============================================================

    // StyledPanel
    public void stylePanel(StyledPanel panel) {
        panel.setBackground(colors.panelBackground());
    }

    // StyledTextField
    public void styleTextField(StyledTextField field) {
        field.setFont(fonts.text());
        field.setForeground(colors.text());
        field.setBackground(Color.WHITE);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(colors.borderSoft()),
                new EmptyBorder(6, 10, 6, 10)
        ));
    }

    // StyledTable
    public void styleTable(StyledTable table) {
        table.setFont(fonts.text());
        table.setForeground(colors.text());
        table.setRowHeight(dims.getTableRowHeight());
        table.setShowGrid(false);
        table.setIntercellSpacing(new Dimension(0, 0));
        table.setFillsViewportHeight(true);

        JTableHeader header = table.getTableHeader();
        header.setBackground(colors.tableHeaderBackground());
        header.setForeground(colors.tableHeaderForeground());
        header.setFont(fonts.text());
    }

    // StyledScrollPane
    public void styleScrollPane(StyledScrollPane scroll) {
        scroll.getViewport().setBackground(colors.background());
        scroll.setBorder(BorderFactory.createLineBorder(colors.borderSoft()));
    }

    // ============================================================
    // SWING ESTÁNDAR (compatibilidad)
    // ============================================================

    public void stylePanel(JPanel panel) {
        panel.setBackground(colors.panelBackground());
    }

    public void styleCard(JPanel panel) {
        panel.setBackground(Color.WHITE);
        panel.setBorder(new EmptyBorder(
                dims.getPadding(),
                dims.getPadding(),
                dims.getPadding(),
                dims.getPadding()
        ));
    }

    public void styleLabelTitle(JLabel label) {
        label.setFont(fonts.title());
        label.setForeground(colors.text());
    }

    public void styleLabel(JLabel label) {
        label.setFont(fonts.text());
        label.setForeground(colors.text());
    }

    public void styleSmallLabel(JLabel label) {
        label.setFont(fonts.small());
        label.setForeground(colors.textSecondary());
    }

    public void styleButtonPrimary(JButton button) {
        button.setFont(fonts.button());
        button.setForeground(Color.WHITE);
        button.setBackground(colors.primary());
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(5, 15, 5, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public void styleButtonSecondary(JButton button) {
        button.setFont(fonts.button());
        button.setForeground(colors.text());
        button.setBackground(new Color(0xE0E0E0));
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(5, 15, 5, 15));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public void styleButton(StyledButton button) {
        button.setFont(fonts.button());
        button.setForeground(Color.WHITE);
        button.setBackground(colors.primary()); // color azul SIEMPRE
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(8, 18, 8, 18));
        button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        // Hover azul más oscuro
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                button.setBackground(colors.primary().darker());
            }

            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                button.setBackground(colors.primary());
            }
        });
    }

}
