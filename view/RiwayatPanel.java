package view;

import dao.PeminjamanDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import ui.UIStyle;

public class RiwayatPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private PeminjamanDAO dao;

    public RiwayatPanel() {
    dao = new PeminjamanDAO();
    setLayout(new BorderLayout(10,10));
    setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    // ===== JUDUL =====
    JLabel title = new JLabel("Riwayat Peminjaman");
    title.setFont(UIStyle.TITLE_FONT);
    title.setBorder(BorderFactory.createEmptyBorder(0,0,10,0));
    add(title, BorderLayout.NORTH);

    // ===== TABLE =====
    model = new DefaultTableModel(
        new Object[]{
            "ID",
            "Kode Aset",
            "Nama Aset",
            "Peminjam",
            "Tanggal Pinjam",
            "Tanggal Kembali",
            "Status"
        }, 0
    );

    table = new JTable(model);
    table.setFont(UIStyle.NORMAL_FONT);
    table.setRowHeight(22);
    table.getTableHeader().setFont(UIStyle.HEADER_FONT);

    // RIWAYAT = READ ONLY
    table.setEnabled(false);
    table.setBackground(new Color(248,248,248));

    add(new JScrollPane(table), BorderLayout.CENTER);

    // ===== INFO =====
    JLabel info = new JLabel("Data riwayat bersifat read-only (arsip)");
    info.setFont(new Font("Segoe UI", Font.ITALIC, 11));
    info.setBorder(BorderFactory.createEmptyBorder(5,5,0,5));
    add(info, BorderLayout.SOUTH);

    loadData();
}


    public void refresh() {
        loadData();
    }

    private void loadData() {
        model.setRowCount(0);
        List<Object[]> list = dao.getRiwayatPeminjaman();

        for (Object[] row : list) {
            model.addRow(row);
        }
    }
}