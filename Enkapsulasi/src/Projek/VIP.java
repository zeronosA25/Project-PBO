package Projek;

public class VIP extends Tiket {

    public VIP() {
        this.namaKonser = "Motion Ime Fest III VIP";
        this.hargaTiket = 750000;
    }

    @Override
    public int hitungTotalBayar() {
        return hargaTiket * jumlahTiket;
    }
}
