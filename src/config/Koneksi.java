package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static Connection koneksi;

    public static Connection getKoneksi() {
    if (koneksi == null) {
        try {
            // Tambahkan baris ini untuk memuat driver secara eksplisit
            Class.forName("com.mysql.cj.jdbc.Driver"); 
            
            String url = "jdbc:mysql://localhost:3306/db_absensi?useSSL=false&serverTimezone=Asia/Shanghai";
            String user = "root";
            String pass = ""; // Sesuaikan password Anda
            
            koneksi = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi Berhasil");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
    }
    return koneksi;
   }
}