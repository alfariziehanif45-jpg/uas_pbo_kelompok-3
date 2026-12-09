package view;

import controller.KaryawanController;
import controller.AbsensiController;
import model.Karyawan;
import model.Absensi;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MainForm extends JFrame {
    
    private KaryawanController controllerKaryawan;
    private AbsensiController controllerAbsensi;

    // Komponen Karyawan
    private DefaultTableModel tableModelKaryawan;
    private JTextField txtNama, txtJabatan, txtTelepon;
    private JTable tblKaryawan;
    private JButton btnSimpanKaryawan, btnUpdateKaryawan, btnHapusKaryawan, btnBersihKaryawan;

    // Komponen Absensi
    private DefaultTableModel tableModelAbsensi;
    private JComboBox<String> cbKaryawan;
    private JTextField txtTanggal;
    private JComboBox<String> cbStatus;
    private JTable tblAbsensi;
    private JButton btnSimpanAbsensi, btnUpdateAbsensi, btnHapusAbsensi, btnBersihAbsensi;

    // === PALET WARNA & FONT ===
    private final Color COLOR_BG = new Color(245, 246, 250); // Abu-abu terang
    private final Color COLOR_PRIMARY = new Color(52, 152, 219); // Biru
    private final Color COLOR_SUCCESS = new Color(46, 204, 113); // Hijau
    private final Color COLOR_DANGER = new Color(231, 76, 60);  // Merah
    private final Font MAIN_FONT = new Font("Segoe UI", Font.PLAIN, 14);
    private final Font BOLD_FONT = new Font("Segoe UI", Font.BOLD, 14);

    public MainForm() {
        setTitle("Sistem Informasi Absensi Karyawan");
        setSize(850, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Ganti warna background utama JFrame
        getContentPane().setBackground(COLOR_BG);

        controllerKaryawan = new KaryawanController(this);
        controllerAbsensi = new AbsensiController(this);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.setFont(BOLD_FONT);
        tabbedPane.setBounds(15, 15, 805, 535);

        JPanel panelKaryawan = new JPanel(null);
        panelKaryawan.setBackground(COLOR_BG);
        JPanel panelAbsensi = new JPanel(null);
        panelAbsensi.setBackground(COLOR_BG);

        setupTabKaryawan(panelKaryawan);
        setupTabAbsensi(panelAbsensi);

        tabbedPane.addTab(" 👤 Data Karyawan ", panelKaryawan);
        tabbedPane.addTab(" 📋 Data Absensi ", panelAbsensi);

        add(tabbedPane);

        loadDataKaryawan();
        loadKaryawanCombo();
        loadDataAbsensi();
    }

    private void setupTabKaryawan(JPanel panel) {
        JLabel lblNama = new JLabel("Nama Karyawan");
        lblNama.setFont(MAIN_FONT);
        lblNama.setBounds(30, 30, 150, 25);
        panel.add(lblNama);

        txtNama = new JTextField();
        txtNama.setFont(MAIN_FONT);
        txtNama.setBounds(30, 60, 300, 35);
        panel.add(txtNama);

        JLabel lblJabatan = new JLabel("Jabatan");
        lblJabatan.setFont(MAIN_FONT);
        lblJabatan.setBounds(30, 110, 150, 25);
        panel.add(lblJabatan);

        txtJabatan = new JTextField();
        txtJabatan.setFont(MAIN_FONT);
        txtJabatan.setBounds(30, 140, 300, 35);
        panel.add(txtJabatan);

        JLabel lblTelepon = new JLabel("No. Telepon");
        lblTelepon.setFont(MAIN_FONT);
        lblTelepon.setBounds(30, 190, 150, 25);
        panel.add(lblTelepon);

        txtTelepon = new JTextField();
        txtTelepon.setFont(MAIN_FONT);
        txtTelepon.setBounds(30, 220, 300, 35);
        panel.add(txtTelepon);

        // --- Tombol dengan Warna (Menggunakan method createButton) ---
        btnSimpanKaryawan = createButton("Simpan", COLOR_SUCCESS);
        btnSimpanKaryawan.setBounds(380, 60, 120, 35);
        panel.add(btnSimpanKaryawan);

        btnUpdateKaryawan = createButton("Update", COLOR_PRIMARY);
        btnUpdateKaryawan.setBounds(380, 110, 120, 35);
        panel.add(btnUpdateKaryawan);

        btnHapusKaryawan = createButton("Hapus", COLOR_DANGER);
        btnHapusKaryawan.setBounds(380, 160, 120, 35);
        panel.add(btnHapusKaryawan);

        btnBersihKaryawan = new JButton("Bersihkan Form");
        btnBersihKaryawan.setFont(MAIN_FONT);
        btnBersihKaryawan.setBounds(520, 60, 150, 35);
        panel.add(btnBersihKaryawan);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 280, 740, 200);
        panel.add(scrollPane);

        tblKaryawan = new JTable();
        tblKaryawan.setFont(MAIN_FONT);
        tblKaryawan.setRowHeight(30);
        tblKaryawan.getTableHeader().setFont(BOLD_FONT);
        
        tableModelKaryawan = new DefaultTableModel(new Object[]{"ID", "Nama", "Jabatan", "No. Telepon"}, 0);
        tblKaryawan.setModel(tableModelKaryawan);
        scrollPane.setViewportView(tblKaryawan);

        btnSimpanKaryawan.addActionListener(e -> controllerKaryawan.simpan());
        btnUpdateKaryawan.addActionListener(e -> controllerKaryawan.update());
        btnHapusKaryawan.addActionListener(e -> controllerKaryawan.hapus());
        btnBersihKaryawan.addActionListener(e -> bersihkanFormKaryawan());

        tblKaryawan.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tblKaryawan.getSelectedRow();
                if (row != -1) {
                    txtNama.setText(tableModelKaryawan.getValueAt(row, 1).toString());
                    txtJabatan.setText(tableModelKaryawan.getValueAt(row, 2).toString());
                    txtTelepon.setText(tableModelKaryawan.getValueAt(row, 3).toString());
                }
            }
        });
    }

    private void setupTabAbsensi(JPanel panel) {
        JLabel lblKaryawan = new JLabel("Pilih Karyawan");
        lblKaryawan.setFont(MAIN_FONT);
        lblKaryawan.setBounds(30, 30, 150, 25);
        panel.add(lblKaryawan);

        cbKaryawan = new JComboBox<>();
        cbKaryawan.setFont(MAIN_FONT);
        cbKaryawan.setBounds(30, 60, 300, 35);
        panel.add(cbKaryawan);

        JLabel lblTanggal = new JLabel("Tanggal (yyyy-mm-dd)");
        lblTanggal.setFont(MAIN_FONT);
        lblTanggal.setBounds(30, 110, 200, 25);
        panel.add(lblTanggal);

        txtTanggal = new JTextField();
        txtTanggal.setFont(MAIN_FONT);
        txtTanggal.setBounds(30, 140, 300, 35);
        panel.add(txtTanggal);

        JLabel lblStatus = new JLabel("Status Kehadiran");
        lblStatus.setFont(MAIN_FONT);
        lblStatus.setBounds(30, 190, 150, 25);
        panel.add(lblStatus);

        cbStatus = new JComboBox<>(new String[]{"Hadir", "Izin", "Sakit", "Alpa"});
        cbStatus.setFont(MAIN_FONT);
        cbStatus.setBounds(30, 220, 300, 35);
        panel.add(cbStatus);

        btnSimpanAbsensi = createButton("Simpan", COLOR_SUCCESS);
        btnSimpanAbsensi.setBounds(380, 60, 120, 35);
        panel.add(btnSimpanAbsensi);

        btnUpdateAbsensi = createButton("Update", COLOR_PRIMARY);
        btnUpdateAbsensi.setBounds(380, 110, 120, 35);
        panel.add(btnUpdateAbsensi);

        btnHapusAbsensi = createButton("Hapus", COLOR_DANGER);
        btnHapusAbsensi.setBounds(380, 160, 120, 35);
        panel.add(btnHapusAbsensi);

        btnBersihAbsensi = new JButton("Bersihkan Form");
        btnBersihAbsensi.setFont(MAIN_FONT);
        btnBersihAbsensi.setBounds(520, 60, 150, 35);
        panel.add(btnBersihAbsensi);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(30, 280, 740, 200);
        panel.add(scrollPane);

        tblAbsensi = new JTable();
        tblAbsensi.setFont(MAIN_FONT);
        tblAbsensi.setRowHeight(30);
        tblAbsensi.getTableHeader().setFont(BOLD_FONT);
        
        tableModelAbsensi = new DefaultTableModel(new Object[]{"ID", "ID Karyawan", "Nama Karyawan", "Tanggal", "Status"}, 0);
        tblAbsensi.setModel(tableModelAbsensi);
        scrollPane.setViewportView(tblAbsensi);

        btnSimpanAbsensi.addActionListener(e -> controllerAbsensi.simpan());
        btnUpdateAbsensi.addActionListener(e -> controllerAbsensi.update());
        btnHapusAbsensi.addActionListener(e -> controllerAbsensi.hapus());
        btnBersihAbsensi.addActionListener(e -> bersihkanFormAbsensi());

        tblAbsensi.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = tblAbsensi.getSelectedRow();
                if (row != -1) {
                    String idKaryawan = tableModelAbsensi.getValueAt(row, 1).toString();
                    for (int i = 0; i < cbKaryawan.getItemCount(); i++) {
                        if (cbKaryawan.getItemAt(i).startsWith(idKaryawan + " - ")) {
                            cbKaryawan.setSelectedIndex(i);
                            break;
                        }
                    }
                    txtTanggal.setText(tableModelAbsensi.getValueAt(row, 3).toString());
                    cbStatus.setSelectedItem(tableModelAbsensi.getValueAt(row, 4).toString());
                }
            }
        });
    }

    // ========================================================
    // METHOD KUNCI: Membuat Tombol dengan Custom Painting
    // ========================================================
    private JButton createButton(String text, Color bgColor) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                // Membuat ujung tombol agak membulat
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                
                // Efek saat tombol diklik atau disorot mouse
                if (getModel().isPressed()) {
                    g2.setColor(bgColor.darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(bgColor.brighter());
                } else {
                    g2.setColor(bgColor);
                }
                
                // Melukis latar belakang tombol
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.dispose();
                
                // Memanggil super agar teks "Simpan/Hapus" tetap digambar di atas warna
                super.paintComponent(g);
            }
        };
        
        btn.setFont(BOLD_FONT);
        btn.setForeground(Color.WHITE); // Warna teks
        btn.setContentAreaFilled(false); // Mematikan background bawaan Java
        btn.setFocusPainted(false); // Menghilangkan kotak fokus saat diklik
        btn.setBorderPainted(false); // Menghilangkan garis tepi bawaan
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR)); 
        
        return btn;
    }

    // ==========================================
    //      METHOD GETTER UNTUK CONTROLLER
    // ==========================================
    public String getNamaKaryawan() { return txtNama.getText(); }
    public String getJabatan() { return txtJabatan.getText(); }
    public String getTelepon() { return txtTelepon.getText(); }
    public int getIdKaryawanSelected() {
        int row = tblKaryawan.getSelectedRow();
        return (row != -1) ? Integer.parseInt(tableModelKaryawan.getValueAt(row, 0).toString()) : -1;
    }

    public int getIdKaryawanComboSelected() {
        String selected = (String) cbKaryawan.getSelectedItem();
        return (selected != null) ? Integer.parseInt(selected.split(" - ")[0]) : -1;
    }
    public String getTanggal() { return txtTanggal.getText(); }
    public String getStatus() { return (String) cbStatus.getSelectedItem(); }
    public int getIdAbsensiSelected() {
        int row = tblAbsensi.getSelectedRow();
        return (row != -1) ? Integer.parseInt(tableModelAbsensi.getValueAt(row, 0).toString()) : -1;
    }

    // ==========================================
    //      METHOD LOAD DATA & BERSIHKAN
    // ==========================================
    public void loadDataKaryawan() {
        try {
            tableModelKaryawan.setRowCount(0);
            List<Karyawan> list = controllerKaryawan.getAllKaryawan();
            for (Karyawan k : list) {
                tableModelKaryawan.addRow(new Object[]{k.getIdKaryawan(), k.getNama(), k.getJabatan(), k.getNoTelepon()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat karyawan: " + e.getMessage());
        }
    }

    public void bersihkanFormKaryawan() {
        txtNama.setText(""); txtJabatan.setText(""); txtTelepon.setText("");
        tblKaryawan.clearSelection();
    }

    public void loadKaryawanCombo() {
        try {
            cbKaryawan.removeAllItems();
            List<Karyawan> list = controllerAbsensi.getKaryawanList();
            for (Karyawan k : list) {
                cbKaryawan.addItem(k.getIdKaryawan() + " - " + k.getNama());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat combo karyawan: " + e.getMessage());
        }
    }

    public void loadDataAbsensi() {
        try {
            tableModelAbsensi.setRowCount(0);
            List<Absensi> list = controllerAbsensi.getAllAbsensi();
            for (Absensi a : list) {
                tableModelAbsensi.addRow(new Object[]{a.getIdAbsensi(), a.getIdKaryawan(), a.getNamaKaryawan(), a.getTanggal(), a.getStatusKehadiran()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat absensi: " + e.getMessage());
        }
    }

    public void bersihkanFormAbsensi() {
        if (cbKaryawan.getItemCount() > 0) cbKaryawan.setSelectedIndex(0);
        txtTanggal.setText(""); cbStatus.setSelectedIndex(0);
        tblAbsensi.clearSelection();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // Mengubah Look and Feel agar mengikuti gaya Windows
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new MainForm().setVisible(true);
        });
    }
}