// package Projek;

// import java.sql.Connection;
// import java.sql.DriverManager;
// import java.sql.SQLException;

// public class DatabaseConnection {
//     public static Connection getConnection() {
//         try {
//             Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/konser", "postgres", "banoga123");
//             System.out.println("Koneksi ke PostgreSQL BERHASIL");
//             return conn;
//         } catch (SQLException e) {
//             System.out.println("Koneksi ke PostgreSQL GAGAL");
//             System.out.println(e.getMessage());
//             return null;
//         }
//     }
// }