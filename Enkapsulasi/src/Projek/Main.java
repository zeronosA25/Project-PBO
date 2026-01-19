// package Projek;

// import java.util.HashMap;
// import java.util.Scanner;

// public class Main {
//     static Scanner input = new Scanner(System.in);

//     public static void main(String[] args) {
//         int pilihan;
//         HashMap<String, Tiket> harga = new HashMap<>();
//         Tiket VVIP = new VVIP();
//         Tiket VIP = new VIP();
//         Tiket Reguler = new Reguler();

//         harga.put("1", VVIP);
//         harga.put("2", VIP);
//         harga.put("3", Reguler);

//         do {
//             System.out.println("\n=== SISTEM PEMESANAN TIKET KONSER ===");
//             System.out.println("1. VVIP");
//             System.out.println("2. VIP");
//             System.out.println("3. Reguler");
//             System.out.println("0. Keluar");
//             System.out.print("Masukkan pilihan tiket kamu: ");
//             pilihan = input.nextInt();

//             try {
//                 Tiket tiket;

//                 switch (pilihan) {
//                     case 1 -> tiket = harga.get("1");
//                     case 2 -> tiket = harga.get("2");
//                     case 3 -> tiket = harga.get("3");
//                     case 0 -> {
//                         System.out.println("Terima kasih udah beli tiketnya kawanku!");
//                         return;
//                     }
//                     default -> {
//                         System.out.println("Pilihan gak ada bro, coba lagi!");
//                         continue;
//                     }
//                 }

//                 System.out.println("Konser : " + tiket.getNamaKonser());
//                 System.out.println("Harga per tiket : Rp " + tiket.getHargaTiket());
//                 System.out.print("Jumlah tiket : ");
//                 tiket.setJumlahTiket(input.nextInt());

//                 int totalBayar = tiket.hitungTotalBayar();
//                 System.out.println("Total Bayar : Rp " + totalBayar);

//                 // === PEMBAYARAN ===
//                 payment payment = new payment(totalBayar, input);
//                 payment.pilihMetode();
//                 payment.bayar();

//                 System.out.println("Metode pembayaran: " + payment.getMetode());

//                 // ==============================
//                 // SIMPAN KE DATABASE
//                 // ==============================
//                 PemesananDAO.simpanPemesanan(
//                         tiket.getNamaKonser(),
//                         tiket.getHargaTiket(),
//                         tiket.getJumlahTiket(),
//                         totalBayar,
//                         payment.getMetode()
//                 );

//             } catch (Exception e) {
//                 System.out.println("Terjadi Exception: " + e.getMessage());
//                 input.nextLine();
//             }

//         } while (true);
//     }
// }
