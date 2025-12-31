package dao;

import config.DatabaseConnection;
import model.Peminjaman;
import java.sql.ResultSet;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PeminjamanDAO {
    
    public void updateStatusAset(int idAset, String status) {
    String sql = "UPDATE aset SET status = ? WHERE id_aset = ?";

    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, status);
        ps.setInt(2, idAset);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    public boolean insertPeminjaman(Peminjaman p) {
        String sql = "INSERT INTO peminjaman (id_aset, nama_peminjam, tanggal_pinjam, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdAset());
            ps.setString(2, p.getNamaPeminjam());
            ps.setString(3, p.getTanggalPinjam());
            ps.setString(4, p.getStatus());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean kembalikanAset(int idPinjam, int idAset, String tanggalKembali) {
    String sqlPeminjaman =
        "UPDATE peminjaman SET tanggal_kembali = ?, status = 'SELESAI' WHERE id_pinjam = ?";

    String sqlAset =
        "UPDATE aset SET status = 'TERSEDIA' WHERE id_aset = ?";

    try (Connection conn = DatabaseConnection.getConnection()) {
        conn.setAutoCommit(false);

        try (PreparedStatement ps1 = conn.prepareStatement(sqlPeminjaman);
             PreparedStatement ps2 = conn.prepareStatement(sqlAset)) {

            ps1.setString(1, tanggalKembali);
            ps1.setInt(2, idPinjam);
            ps1.executeUpdate();

            ps2.setInt(1, idAset);
            ps2.executeUpdate();

            conn.commit();
            return true;
        }

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}
    public List<Object[]> getPeminjamanAktif() {
    List<Object[]> list = new ArrayList<>();
    String sql = """
        SELECT p.id_pinjam, a.id_aset, a.kode_aset, a.nama_aset, p.nama_peminjam
        FROM peminjaman p
        JOIN aset a ON p.id_aset = a.id_aset
        WHERE p.status = 'AKTIF'
    """;

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("id_pinjam"),
                rs.getInt("id_aset"),
                rs.getString("kode_aset"),
                rs.getString("nama_aset"),
                rs.getString("nama_peminjam")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
    public List<Object[]> getRiwayatPeminjaman() {
    List<Object[]> list = new ArrayList<>();
    String sql = """
        SELECT 
            p.id_pinjam,
            a.kode_aset,
            a.nama_aset,
            p.nama_peminjam,
            p.tanggal_pinjam,
            p.tanggal_kembali,
            p.status
        FROM peminjaman p
        JOIN aset a ON p.id_aset = a.id_aset
        ORDER BY p.id_pinjam DESC
    """;

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql);
         ResultSet rs = ps.executeQuery()) {

        while (rs.next()) {
            list.add(new Object[]{
                rs.getInt("id_pinjam"),
                rs.getString("kode_aset"),
                rs.getString("nama_aset"),
                rs.getString("nama_peminjam"),
                rs.getString("tanggal_pinjam"),
                rs.getString("tanggal_kembali"),
                rs.getString("status")
            });
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
    return list;
}
    public void updateKondisiAset(int idAset, String kondisi) {
    String sql = "UPDATE aset SET kondisi = ? WHERE id_aset = ?";
    try (Connection c = DatabaseConnection.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {

        ps.setString(1, kondisi);
        ps.setInt(2, idAset);
        ps.executeUpdate();

    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
