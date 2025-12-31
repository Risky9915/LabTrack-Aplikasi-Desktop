package ui;

import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class StatusCellRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(
            javax.swing.JTable table, Object value,
            boolean isSelected, boolean hasFocus,
            int row, int column) {

        Component c = super.getTableCellRendererComponent(
                table, value, isSelected, hasFocus, row, column);

        c.setForeground(Color.BLACK);

        if (value != null) {
            String status = value.toString();

            switch (status) {
                case "TERSEDIA":
                    c.setBackground(new Color(220, 245, 220)); // hijau lembut
                    break;
                case "DIPINJAM":
                    c.setBackground(new Color(255, 245, 200)); // kuning lembut
                    break;
                case "SELESAI":
                    c.setBackground(new Color(235, 235, 235)); // abu-abu
                    break;
                default:
                    c.setBackground(Color.WHITE);
            }
        }

        if (isSelected) {
            c.setBackground(new Color(180, 200, 240));
        }

        return c;
    }
}