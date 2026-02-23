package view.theme.components;

import view.theme.ThemeManager;

import javax.swing.*;
import javax.swing.table.JTableHeader;
import java.awt.*;

public class StyledTable extends JTable {

    public StyledTable() {
        super();
        applyStyle();
    }

    public StyledTable(javax.swing.table.TableModel model) {
        super(model);
        applyStyle();
    }

    private void applyStyle() {
        var theme = ThemeManager.get();

        // Fuente y colores
        setFont(theme.fonts().text());                 // ← antes: normal()
        setForeground(theme.colors().text());
        setBackground(theme.colors().background());

        // Altura de fila
        setRowHeight(theme.dims().getTableRowHeight());

        // Estilo general
        setShowGrid(false);
        setIntercellSpacing(new Dimension(0, 0));
        setFillsViewportHeight(true);

        // Encabezado
        JTableHeader header = getTableHeader();
        header.setBackground(theme.colors().tableHeaderBackground());
        header.setForeground(theme.colors().tableHeaderForeground());
        header.setFont(theme.fonts().text());          // ← antes: normal()
    }
}