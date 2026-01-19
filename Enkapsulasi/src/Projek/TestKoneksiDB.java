// package Projek;

// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.ResultSet;
// import java.sql.Statement;

// public class TestKoneksiDB {

//     public static void main(String[] args) {

//         String url = "jdbc:postgresql://localhost:5432/konser";
//         String user = "postgres";
//         String password = "banoga123"; // ganti sesuai DB lu

//         try {
//             // Test koneksi
//             Connection conn = DriverManager.getConnection(url, user, password);
//             System.out.println("✅ KONEKSI KE DATABASE BERHASIL!");

//             // Test query sederhana
//             Statement stmt = conn.createStatement();
//             ResultSet rs = stmt.executeQuery("SELECT 1");

//             if (rs.next()) {
//                 System.out.println("✅ QUERY TEST BERHASIL, HASIL = " + rs.getInt(1));
//             }

//             conn.close();
//         } catch (Exception e) {
//             System.out.println("❌ KONEKSI GAGAL!");
//             System.out.println(e.getMessage());
//         }
//     }
// }
