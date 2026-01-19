package Projek;

import java.util.Scanner;

public class payment implements pembayaran {

    private String metode;
    private final int totalBayar;
    private final Scanner input;

    public payment(int totalBayar, Scanner input) {
        this.totalBayar = totalBayar;
        this.input = input;
    }

    public String pilihMetode() {
        System.out.println("\n=== Metode Pembayaran ===");
        System.out.println("1. Cash");
        System.out.println("2. Gopay");
        System.out.println("3. Dana");
        System.out.println("4. BCA");
        System.out.print("Pilih metode: ");
        int pilih = input.nextInt();

        metode = switch (pilih) {
            case 1 -> "Cash";
            case 2 -> "Gopay";
            case 3 -> "Dana";
            case 4 -> "BCA";
            default -> "Cash";
        };
        return metode;
    }

    @Override
    public void bayar() {
        System.out.println("Pembayaran sebesar Rp " + totalBayar + " berhasil!");
    }

    public String getMetode() {
        return metode;
    }
}
