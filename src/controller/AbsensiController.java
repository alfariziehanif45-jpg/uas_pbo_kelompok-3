package controller;

import model.Absensi;
import model.AbsensiDAO;
import model.Karyawan;
import view.MainForm; // Ganti import ke MainForm
import javax.swing.JOptionPane;

public class AbsensiController {

    private MainForm view; // Gunakan MainForm
    private AbsensiDAO dao;

    public AbsensiController(MainForm view) {
        this.view = view;
        this.dao = new AbsensiDAO();
    }

    public void simpan() {
        try {
            int idKaryawan = view.getIdKaryawanComboSelected();
            if (idKaryawan == -1) {
                JOptionPane.showMessageDialog(view, "Pilih karyawan terlebih dahulu!");
                return;
            }
            Absensi a = new Absensi(0, idKaryawan, "", view.getTanggal(), view.getStatus());
            dao.insert(a);
            JOptionPane.showMessageDialog(view, "Data absensi berhasil disimpan!");
            view.loadDataAbsensi();
            view.bersihkanFormAbsensi();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(view, "Format tanggal salah! Gunakan yyyy-mm-dd");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
        }
    }

    public void update() {
        int id = view.getIdAbsensiSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data absensi di tabel terlebih dahulu!");
            return;
        }
        try {
            int idKaryawan = view.getIdKaryawanComboSelected();
            Absensi a = new Absensi(id, idKaryawan, "", view.getTanggal(), view.getStatus());
            dao.update(a);
            JOptionPane.showMessageDialog(view, "Data absensi berhasil diperbarui!");
            view.loadDataAbsensi();
            view.bersihkanFormAbsensi();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(view, "Format tanggal salah! Gunakan yyyy-mm-dd");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
        }
    }

    public void hapus() {
        int id = view.getIdAbsensiSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data absensi di tabel terlebih dahulu!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus data absensi ini?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.delete(id);
                JOptionPane.showMessageDialog(view, "Data absensi berhasil dihapus!");
                view.loadDataAbsensi();
                view.bersihkanFormAbsensi();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
            }
        }
    }

    public java.util.List<Absensi> getAllAbsensi() throws Exception {
        return dao.getAll();
    }

    public java.util.List<Karyawan> getKaryawanList() throws Exception {
        return dao.getKaryawanList();
    }
}
