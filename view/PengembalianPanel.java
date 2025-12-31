package view;

import dao.PeminjamanDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import ui.UIStyle;

public class PengembalianPanel extends JPanel {

    private JTable table;
    private DefaultTableModel model;
    private PeminjamanDAO dao;
    private JComboBox<String> cbKondisiKembali;

    public PengembalianPanel() {
    dao = new PeminjamanDAO();
    setLayout(new BorderLayout(10,10));
    setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    JLabel title = new JLabel("Pengembalian Aset");
    title.setFont(UIStyle.TITLE_FONT);
    add(title, BorderLayout.NORTH);

    model = new DefaultTableModel(
        new Object[]{"ID Pinjam", "ID Aset", "Kode", "Nama Aset", "Peminjam"}, 0
    );

    table = new JTable(model);
    table.setFont(UIStyle.NORMAL_FONT);
    table.setRowHeight(22);
    table.getTableHeader().setFont(UIStyle.HEADER_FONT);

    add(new JScrollPane(table), BorderLayout.CENTER);

    // ===== PANEL BAWAH =====
    JButton btnKembali = new JButton("Kembalikan Aset");
    btnKembali.setFont(UIStyle.HEADER_FONT);
    btnKembali.setFocusPainted(false);

    cbKondisiKembali = new JComboBox<>(new String[]{"Baik", "Rusak"});
    cbKondisiKembali.setFont(UIStyle.NORMAL_FONT);

    JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
    bottom.add(new JLabel("Kondisi Pengembalian"));
    bottom.add(cbKondisiKembali);
    bottom.add(btnKembali);

    add(bottom, BorderLayout.SOUTH);

    btnKembali.addActionListener(e -> kembalikan());

    loadData();
}

    private void loadData() {
        model.setRowCount(0);
        List<Object[]> list = dao.getPeminjamanAktif();
        for (Object[] row : list) {
            model.addRow(row);
        }
    }

    private void kembalikan() {
    int row = table.getSelectedRow();
    if (row == -1) {
        JOptionPane.showMessageDialog(this, "Pilih data dulu");
        return;
    }

    int idPinjam = (int) model.getValueAt(row, 0);
    int idAset   = (int) model.getValueAt(row, 1);
    String kondisi = cbKondisiKembali.getSelectedItem().toString();

    boolean sukses = dao.kembalikanAset(
        idPinjam,
        idAset,
        LocalDate.now().toString()
    );

    if (sukses) {
        if (kondisi.equals("Rusak")) {
            dao.updateKondisiAset(idAset, "Rusak");
            dao.updateStatusAset(idAset, "RUSAK");
        } else {
            dao.updateKondisiAset(idAset, "Baik");
            dao.updateStatusAset(idAset, "TERSEDIA");
        }

        JOptionPane.showMessageDialog(this, "Aset dikembalikan");
        loadData();
    }
}
    public void refresh() {
    loadData();
}
}