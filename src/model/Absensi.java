package model;

public class Absensi {

    private int idAbsensi;
    private int idKaryawan;
    private String namaKaryawan; // Untuk menampilkan nama di tabel (hasil JOIN)
    private String tanggal;
    private String statusKehadiran;

    public Absensi(int idAbsensi, int idKaryawan, String namaKaryawan, String tanggal, String statusKehadiran) {
        this.idAbsensi = idAbsensi;
        this.idKaryawan = idKaryawan;
        this.namaKaryawan = namaKaryawan;
        this.tanggal = tanggal;
        this.statusKehadiran = statusKehadiran;
    }

    // Getter dan Setter
    public int getIdAbsensi() {
        return idAbsensi;
    }

    public void setIdAbsensi(int idAbsensi) {
        this.idAbsensi = idAbsensi;
    }

    public int getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(int idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaKaryawan() {
        return namaKaryawan;
    }

    public void setNamaKaryawan(String namaKaryawan) {
        this.namaKaryawan = namaKaryawan;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public String getStatusKehadiran() {
        return statusKehadiran;
    }

    public void setStatusKehadiran(String statusKehadiran) {
        this.statusKehadiran = statusKehadiran;
    }
}
