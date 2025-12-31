package view;

import dao.AsetDAO;
import dao.PeminjamanDAO;
import model.Aset;
import model.Peminjaman;

import ui.UIStyle;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class PeminjamanPanel extends JPanel {

    private JComboBox<Aset> cbAset;
    private JTextField tfPeminjam;
    private AsetDAO asetDAO;
    private PeminjamanDAO peminjamanDAO;

    public PeminjamanPanel() {
    asetDAO = new AsetDAO();
    peminjamanDAO = new PeminjamanDAO();

    setLayout(new BorderLayout());
    setBorder(BorderFactory.createEmptyBorder(15,15,15,15));

    // ===== JUDUL =====
    JLabel title = new JLabel("Peminjaman Aset");
    title.setFont(UIStyle.TITLE_FONT);
    title.setBorder(BorderFactory.createEmptyBorder(0,0,15,0));
    add(title, BorderLayout.NORTH);

    // ===== FORM =====
    JPanel form = new JPanel(new GridLayout(3, 2, 10, 10));

    cbAset = new JComboBox<>();
    tfPeminjam = new JTextField();

    cbAset.setFont(UIStyle.NORMAL_FONT);
    tfPeminjam.setFont(UIStyle.NORMAL_FONT);

    loadAsetTersedia();

    JButton btnPinjam = new JButton("Pinjam");
    btnPinjam.setFont(UIStyle.HEADER_FONT);
    btnPinjam.setFocusPainted(false);

    form.add(new JLabel("Pilih Aset"));
    form.add(cbAset);
    form.add(new JLabel("Nama Peminjam"));
    form.add(tfPeminjam);
    form.add(new JLabel(""));
    form.add(btnPinjam);

    add(form, BorderLayout.CENTER);

    // ===== EVENT =====
    btnPinjam.addActionListener(e -> pinjamAset());
}

    private void loadAsetTersedia() {
        List<Aset> list = asetDAO.getAllAset();
        cbAset.removeAllItems();

        for (Aset a : list) {
            if (a.getStatus().equals("TERSEDIA")) {
                cbAset.addItem(a);
            }
        }
    }

    private void pinjamAset() {
        Aset aset = (Aset) cbAset.getSelectedItem();
        String nama = tfPeminjam.getText();

        if (aset == null || nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data tidak lengkap");
            return;
        }

        Peminjaman p = new Peminjaman(
                aset.getIdAset(),
                nama,
                LocalDate.now().toString(),
                "AKTIF"
        );

        if (peminjamanDAO.insertPeminjaman(p)) {
            asetDAO.updateStatusAset(aset.getIdAset(), "DIPINJAM");
            JOptionPane.showMessageDialog(this, "Aset berhasil dipinjam");
            loadAsetTersedia();
            tfPeminjam.setText("");
        }
    }
    public void refresh() {
    loadAsetTersedia();
}
}
