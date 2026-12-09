package model;

import config.Koneksi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AbsensiDAO {

    private Connection conn;

    public AbsensiDAO() {
        this.conn = Koneksi.getKoneksi();
    }

    public void insert(Absensi absensi) throws SQLException {
        String sql = "INSERT INTO absensi (id_karyawan, tanggal, status_kehadiran) VALUES (?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, absensi.getIdKaryawan());
            ps.setDate(2, Date.valueOf(absensi.getTanggal())); // Format yyyy-mm-dd
            ps.setString(3, absensi.getStatusKehadiran());
            ps.executeUpdate();
        }
    }

    public void update(Absensi absensi) throws SQLException {
        String sql = "UPDATE absensi SET id_karyawan=?, tanggal=?, status_kehadiran=? WHERE id_absensi=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, absensi.getIdKaryawan());
            ps.setDate(2, Date.valueOf(absensi.getTanggal()));
            ps.setString(3, absensi.getStatusKehadiran());
            ps.setInt(4, absensi.getIdAbsensi());
            ps.executeUpdate();
        }
    }

    public void delete(int idAbsensi) throws SQLException {
        String sql = "DELETE FROM absensi WHERE id_absensi=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAbsensi);
            ps.executeUpdate();
        }
    }

    // Menggunakan JOIN untuk mendapatkan nama karyawan
    public List<Absensi> getAll() throws SQLException {
        List<Absensi> list = new ArrayList<>();
        String sql = "SELECT a.*, k.nama FROM absensi a JOIN karyawan k ON a.id_karyawan = k.id_karyawan";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Absensi(
                        rs.getInt("id_absensi"),
                        rs.getInt("id_karyawan"),
                        rs.getString("nama"),
                        rs.getString("tanggal"),
                        rs.getString("status_kehadiran")
                ));
            }
        }
        return list;
    }

    // Mengambil list karyawan untuk ditampilkan di ComboBox
    public List<Karyawan> getKaryawanList() throws SQLException {
        List<Karyawan> list = new ArrayList<>();
        String sql = "SELECT id_karyawan, nama FROM karyawan";
        try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Karyawan(rs.getInt("id_karyawan"), rs.getString("nama"), "", ""));
            }
        }
        return list;
    }
}
