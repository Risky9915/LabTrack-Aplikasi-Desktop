package view;

import dao.AsetDAO;
import model.Aset;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import ui.UIStyle;
import ui.StatusCellRenderer;

public class AsetPanel extends JPanel {

    private JTable tableAset;
    private DefaultTableModel tableModel;
    private JTextField tfKode, tfNama;
    private JComboBox<String> cbKondisi;
    private AsetDAO asetDAO;

public AsetPanel() {

    asetDAO = new AsetDAO();
    setLayout(new BorderLayout());

    // ===== JUDUL =====
    JLabel title = new JLabel("Data Aset Laboratorium");
    title.setFont(UIStyle.TITLE_FONT);
    title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    add(title, BorderLayout.NORTH);

    // ===== TABLE =====
    tableModel = new DefaultTableModel(
            new Object[]{"ID", "Kode", "Nama", "Kondisi", "Status"}, 0
    );
    tableAset = new JTable(tableModel);

    tableAset.setFont(UIStyle.NORMAL_FONT);
    tableAset.setRowHeight(22);
    tableAset.getTableHeader().setFont(UIStyle.HEADER_FONT);

    // WARNA STATUS
    tableAset.getColumnModel()
            .getColumn(4)
            .setCellRenderer(new StatusCellRenderer());

    add(new JScrollPane(tableAset), BorderLayout.CENTER);

    // ===== FORM =====
    JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 10));
    formPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

    tfKode = new JTextField();
    tfNama = new JTextField();
    cbKondisi = new JComboBox<>(new String[]{"Baik", "Rusak"});

    tfKode.setFont(UIStyle.NORMAL_FONT);
    tfNama.setFont(UIStyle.NORMAL_FONT);
    cbKondisi.setFont(UIStyle.NORMAL_FONT);

    JButton btnTambah = new JButton("Tambah Aset");
    btnTambah.setFont(UIStyle.HEADER_FONT);
    btnTambah.setFocusPainted(false);

    formPanel.add(new JLabel("Kode Aset"));
    formPanel.add(tfKode);
    formPanel.add(new JLabel("Nama Aset"));
    formPanel.add(tfNama);

    formPanel.add(new JLabel("Kondisi"));
    formPanel.add(cbKondisi);
    formPanel.add(new JLabel(""));
    formPanel.add(btnTambah);

    add(formPanel, BorderLayout.SOUTH);

    // ===== EVENT =====
    btnTambah.addActionListener(e -> tambahAset());

    loadData();
}

    private void loadData() {
        tableModel.setRowCount(0);
        List<Aset> list = asetDAO.getAllAset();

        for (Aset a : list) {
            tableModel.addRow(new Object[]{
                    a.getIdAset(),
                    a.getKodeAset(),
                    a.getNamaAset(),
                    a.getKondisi(),
                    a.getStatus()
            });
        }
    }

    private void tambahAset() {
        String kode = tfKode.getText();
        String nama = tfNama.getText();
        String kondisi = cbKondisi.getSelectedItem().toString();

        if (kode.isEmpty() || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak boleh kosong");
            return;
        }

        Aset aset = new Aset(kode, nama, kondisi, "TERSEDIA");
        boolean sukses = asetDAO.insertAset(aset);

        if (sukses) {
            loadData();
            tfKode.setText("");
            tfNama.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal menambah aset");
        }
    }
    public void refresh() {
    loadData();
}
}