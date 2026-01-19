package Projek;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PemesananDAO {

    private static final String URL = "jdbc:postgresql://localhost:5432/konser";
    private static final String USER = "postgres";
    private static final String PASS = "banoga123"; // sesuaikan password DB

    // ================== SIMPAN PEMESANAN ==================
    public static void simpanPemesanan(
            String namaPembeli,
            String jenisTiket,
            int jumlah,
            int total,
            String metodePembayaran
    ) {
        String sql = """
            INSERT INTO pemesanan 
            (nama_pembeli, jenis_tiket, jumlah, total, metode_pembayaran)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, namaPembeli);
            ps.setString(2, jenisTiket);
            ps.setInt(3, jumlah);
            ps.setInt(4, total);
            ps.setString(5, metodePembayaran);

            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal simpan: " + e.getMessage());
        }
    }

    // ================== RIWAYAT ==================
    public static String getRiwayat() {
        StringBuilder sb = new StringBuilder("=== RIWAYAT PEMESANAN ===\n\n");

        String sql = "SELECT * FROM pemesanan ORDER BY id DESC";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                sb.append("ID: ").append(rs.getInt("id")).append("\n");
                sb.append("Nama: ").append(rs.getString("nama_pembeli")).append("\n");
                sb.append("Tiket: ").append(rs.getString("jenis_tiket")).append("\n");
                sb.append("Jumlah: ").append(rs.getInt("jumlah")).append("\n");
                sb.append("Total: ").append(rs.getInt("total")).append("\n");
                sb.append("Metode: ").append(rs.getString("metode_pembayaran")).append("\n");
                sb.append("Tanggal: ").append(rs.getTimestamp("tanggal")).append("\n");
                sb.append("---------------------------\n");
            }

        } catch (Exception e) {
            return "Gagal mengambil data: " + e.getMessage();
        }

        return sb.toString();
    }

    // ================== CEK PESANAN EXIST ==================
    public static boolean pesananExists(int id) {
        String sql = "SELECT COUNT(*) FROM pemesanan WHERE id=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            System.out.println("Gagal cek pesanan: " + e.getMessage());
        }

        return false;
    }

    // ================== CEK RIWAYAT KOSONG ==================
    public static boolean isRiwayatKosong() {
        String sql = "SELECT COUNT(*) FROM pemesanan";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) == 0;
            }

        } catch (Exception e) {
            System.out.println("Gagal cek riwayat: " + e.getMessage());
        }

        return true;
    }

    // ================== UPDATE JUMLAH ==================
    public static void updateJumlah(int id, int jumlah, int total) {
        String sql = "UPDATE pemesanan SET jumlah=?, total=? WHERE id=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jumlah);
            ps.setInt(2, total);
            ps.setInt(3, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal update: " + e.getMessage());
        }
    }

    // ================== HAPUS PESANAN ==================
    public static void hapusPesanan(int id) {
        String sql = "DELETE FROM pemesanan WHERE id=?";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            System.out.println("Gagal hapus: " + e.getMessage());
        }
    }
}
