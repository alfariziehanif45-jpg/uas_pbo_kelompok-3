package controller;

import model.Karyawan;
import model.KaryawanDAO;
import view.MainForm; // Ganti import ke MainForm
import javax.swing.JOptionPane;

public class KaryawanController {
    private MainForm view; // Gunakan MainForm
    private KaryawanDAO dao;

    public KaryawanController(MainForm view) {
        this.view = view;
        this.dao = new KaryawanDAO();
    }

    public void simpan() {
        try {
            // Gunakan method getter yang baru
            Karyawan k = new Karyawan(0, view.getNamaKaryawan(), view.getJabatan(), view.getTelepon());
            dao.insert(k);
            JOptionPane.showMessageDialog(view, "Data berhasil disimpan!");
            view.loadDataKaryawan();
            view.loadKaryawanCombo(); // Refresh combo box di tab absensi
            view.bersihkanFormKaryawan();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
        }
    }

    public void update() {
        int id = view.getIdKaryawanSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
            return;
        }
        try {
            Karyawan k = new Karyawan(id, view.getNamaKaryawan(), view.getJabatan(), view.getTelepon());
            dao.update(k);
            JOptionPane.showMessageDialog(view, "Data berhasil diperbarui!");
            view.loadDataKaryawan();
            view.loadKaryawanCombo();
            view.bersihkanFormKaryawan();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
        }
    }

    public void hapus() {
        int id = view.getIdKaryawanSelected();
        if (id == -1) {
            JOptionPane.showMessageDialog(view, "Pilih data terlebih dahulu!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(view, "Yakin ingin menghapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                dao.delete(id);
                JOptionPane.showMessageDialog(view, "Data berhasil dihapus!");
                view.loadDataKaryawan();
                view.loadKaryawanCombo();
                view.bersihkanFormKaryawan();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(view, "Error: " + e.getMessage());
            }
        }
    }

    public java.util.List<Karyawan> getAllKaryawan() throws Exception {
        return dao.getAll();
    }
} 