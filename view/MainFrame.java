package view;

import javax.swing.*;

public class MainFrame extends JFrame {

    private AsetPanel asetPanel;
    private PeminjamanPanel peminjamanPanel;
    private PengembalianPanel pengembalianPanel;
    private RiwayatPanel riwayatPanel;

    public MainFrame() {
        setTitle("LABTRACK - Manajemen Laboratorium");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        asetPanel = new AsetPanel();
        peminjamanPanel = new PeminjamanPanel();
        pengembalianPanel = new PengembalianPanel();
        riwayatPanel = new RiwayatPanel();

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Data Aset", asetPanel);
        tabbedPane.addTab("Peminjaman", peminjamanPanel);
        tabbedPane.addTab("Pengembalian", pengembalianPanel);
        tabbedPane.addTab("Riwayat", riwayatPanel);
        

        // 🔥 INI KUNCI
        tabbedPane.addChangeListener(e -> {
            asetPanel.refresh();
            peminjamanPanel.refresh();
            pengembalianPanel.refresh();
            riwayatPanel.refresh();
        });

        add(tabbedPane);
    }
}