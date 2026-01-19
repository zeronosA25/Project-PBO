package Projek;

import java.awt.*;
import java.util.HashMap;
import javax.swing.*;

public class MainGUI {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Sistem Pemesanan Tiket Konser");
        frame.setSize(600, 700);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // ================== DATA TIKET ==================
        HashMap<String, Tiket> mapTiket = new HashMap<>();
        mapTiket.put("VVIP", new VVIP());
        mapTiket.put("VIP", new VIP());
        mapTiket.put("Reguler", new Reguler());

        // ================== PANEL UTAMA ==================
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        frame.add(mainPanel);

        // ================== PANEL JUDUL ==================
        JPanel panelJudul = new JPanel();
        panelJudul.setBackground(new Color(70, 130, 180));
        JLabel lblJudul = new JLabel("PEMESANAN TIKET KONSER");
        lblJudul.setFont(new Font("Arial", Font.BOLD, 18));
        lblJudul.setForeground(Color.WHITE);
        panelJudul.add(lblJudul);
        mainPanel.add(panelJudul, BorderLayout.NORTH);

        // ================== PANEL FORM ==================
        JPanel panelForm = new JPanel();
        panelForm.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Nama Pembeli
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        JLabel lblNama = new JLabel("Nama Pembeli:");
        panelForm.add(lblNama, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTextField txtNama = new JTextField();
        panelForm.add(txtNama, gbc);

        // Jenis Tiket
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        JLabel lblTiket = new JLabel("Jenis Tiket:");
        panelForm.add(lblTiket, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JComboBox<String> cbTiket = new JComboBox<>(new String[]{"VVIP", "VIP", "Reguler"});
        panelForm.add(cbTiket, gbc);

        // Jumlah Tiket
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        JLabel lblJumlah = new JLabel("Jumlah Tiket:");
        panelForm.add(lblJumlah, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTextField txtJumlah = new JTextField();
        panelForm.add(txtJumlah, gbc);

        // Total Bayar
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        JLabel lblTotal = new JLabel("Total Bayar:");
        panelForm.add(lblTotal, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.7;
        JTextField txtTotal = new JTextField();
        txtTotal.setEditable(false);
        panelForm.add(txtTotal, gbc);

        // Button Hitung
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        JButton btnHitung = new JButton("Hitung Total");
        panelForm.add(btnHitung, gbc);

        mainPanel.add(panelForm, BorderLayout.CENTER);

        // ================== PANEL TOMBOL ==================
        JPanel panelButtons = new JPanel();
        panelButtons.setLayout(new GridLayout(5, 1, 0, 8));

        JButton btnBayar = new JButton("Bayar & Simpan");
        btnBayar.setBackground(new Color(34, 139, 34));
        btnBayar.setForeground(Color.WHITE);
        btnBayar.setFocusPainted(false);
        panelButtons.add(btnBayar);

        JButton btnRiwayat = new JButton("Lihat Riwayat");
        btnRiwayat.setBackground(new Color(0, 102, 204));
        btnRiwayat.setForeground(Color.WHITE);
        btnRiwayat.setFocusPainted(false);
        panelButtons.add(btnRiwayat);

        JButton btnEdit = new JButton("Edit Pesanan");
        btnEdit.setBackground(new Color(255, 140, 0));
        btnEdit.setForeground(Color.WHITE);
        btnEdit.setFocusPainted(false);
        panelButtons.add(btnEdit);

        JButton btnHapus = new JButton("Hapus Pesanan");
        btnHapus.setBackground(new Color(220, 20, 60));
        btnHapus.setForeground(Color.WHITE);
        btnHapus.setFocusPainted(false);
        panelButtons.add(btnHapus);

        mainPanel.add(panelButtons, BorderLayout.SOUTH);

        // ================== HITUNG ==================
        btnHitung.addActionListener(e -> {
            try {
                Tiket tiket = mapTiket.get(cbTiket.getSelectedItem().toString());
                int jumlah = Integer.parseInt(txtJumlah.getText());
                tiket.setJumlahTiket(jumlah);
                txtTotal.setText(String.valueOf(tiket.hitungTotalBayar()));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Input jumlah tidak valid!");
            }
        });

        // ================== SIMPAN ==================
        btnBayar.addActionListener(e -> {
            try {
                if (txtNama.getText().isEmpty() || txtTotal.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Lengkapi data dulu!");
                    return;
                }

                PemesananDAO.simpanPemesanan(
                        txtNama.getText(),
                        cbTiket.getSelectedItem().toString(),
                        Integer.parseInt(txtJumlah.getText()),
                        Integer.parseInt(txtTotal.getText()),
                        "Cash"
                );

                JOptionPane.showMessageDialog(frame, "Data tersimpan!");

                txtNama.setText("");
                txtJumlah.setText("");
                txtTotal.setText("");

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Gagal simpan data!");
            }
        });

        // ================== RIWAYAT ==================
        btnRiwayat.addActionListener(e -> {
            JTextArea area = new JTextArea(PemesananDAO.getRiwayat());
            area.setEditable(false);
            JScrollPane scroll = new JScrollPane(area);
            scroll.setPreferredSize(new java.awt.Dimension(400, 300));

            JOptionPane.showMessageDialog(frame, scroll,
                    "Riwayat Pemesanan", JOptionPane.INFORMATION_MESSAGE);
        });

        // ================== EDIT ==================
        btnEdit.addActionListener(e -> {
            try {
                if (PemesananDAO.isRiwayatKosong()) {
                    JOptionPane.showMessageDialog(frame, "Riwayat pemesanan masih kosong!");
                    return;
                }

                int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Masukkan ID Pesanan:"));
                
                if (!PemesananDAO.pesananExists(id)) {
                    JOptionPane.showMessageDialog(frame, "ID pesanan tidak ditemukan!");
                    return;
                }

                int jumlah = Integer.parseInt(JOptionPane.showInputDialog(frame, "Jumlah Baru:"));

                Tiket tiket = mapTiket.get(cbTiket.getSelectedItem().toString());
                tiket.setJumlahTiket(jumlah);

                PemesananDAO.updateJumlah(id, jumlah, tiket.hitungTotalBayar());
                JOptionPane.showMessageDialog(frame, "Pesanan berhasil diupdate!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Input tidak valid!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Gagal mengedit pesanan!");
            }
        });

        // ================== HAPUS ==================
        btnHapus.addActionListener(e -> {
            try {
                if (PemesananDAO.isRiwayatKosong()) {
                    JOptionPane.showMessageDialog(frame, "Riwayat pemesanan masih kosong!");
                    return;
                }

                int id = Integer.parseInt(JOptionPane.showInputDialog(frame, "Masukkan ID Pesanan:"));
                
                if (!PemesananDAO.pesananExists(id)) {
                    JOptionPane.showMessageDialog(frame, "ID pesanan tidak ditemukan!");
                    return;
                }

                PemesananDAO.hapusPesanan(id);
                JOptionPane.showMessageDialog(frame, "Pesanan berhasil dihapus!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Input tidak valid!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Gagal menghapus pesanan!");
            }
        });

        frame.setVisible(true);
    }
}
