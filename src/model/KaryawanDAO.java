package model;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KaryawanDAO {
    private Connection conn;

    public KaryawanDAO() {
        this.conn = Koneksi.getKoneksi();
    }

    public void insert(Karyawan karyawan) throws SQLException {
        String sql = "INSERT INTO karyawan (nama, jabatan, no_telepon) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, karyawan.getNama());
            ps.setString(2, karyawan.getJabatan());
            ps.setString(3, karyawan.getNoTelepon());
            ps.executeUpdate();
        }
    }

    public void update(Karyawan karyawan) throws SQLException {
        String sql = "UPDATE karyawan SET nama=?, jabatan=?, no_telepon=? WHERE id_karyawan=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, karyawan.getNama());
            ps.setString(2, karyawan.getJabatan());
            ps.setString(3, karyawan.getNoTelepon());
            ps.setInt(4, karyawan.getIdKaryawan());
            ps.executeUpdate();
        }
    }

    public void delete(int idKaryawan) throws SQLException {
        String sql = "DELETE FROM karyawan WHERE id_karyawan=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idKaryawan);
            ps.executeUpdate();
        }
    }

    public List<Karyawan> getAll() throws SQLException {
        List<Karyawan> list = new ArrayList<>();
        String sql = "SELECT * FROM karyawan";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Karyawan(
                    rs.getInt("id_karyawan"),
                    rs.getString("nama"),
                    rs.getString("jabatan"),
                    rs.getString("no_telepon")
                ));
            }
        }
        return list;
    }
}