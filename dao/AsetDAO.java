package dao;

import config.DatabaseConnection;
import model.Aset;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class AsetDAO {

    // Ambil semua data aset
    public List<Aset> getAllAset() {
        List<Aset> list = new ArrayList<>();
        String sql = "SELECT * FROM aset";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Aset a = new Aset(
                        rs.getInt("id_aset"),
                        rs.getString("kode_aset"),
                        rs.getString("nama_aset"),
                        rs.getString("kondisi"),
                        rs.getString("status")
                );
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Insert aset baru
    public boolean insertAset(Aset aset) {
        String sql = "INSERT INTO aset (kode_aset, nama_aset, kondisi, status) VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, aset.getKodeAset());
            ps.setString(2, aset.getNamaAset());
            ps.setString(3, aset.getKondisi());
            ps.setString(4, aset.getStatus());

            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    public boolean updateStatusAset(int idAset, String status) {
    String sql = "UPDATE aset SET status = ? WHERE id_aset = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, status);
        ps.setInt(2, idAset);
        ps.executeUpdate();
        return true;

    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

}