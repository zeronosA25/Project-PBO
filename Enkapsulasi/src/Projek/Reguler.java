package Projek;

public class Reguler extends Tiket {

    public Reguler() {
        this.namaKonser = "Motion Ime Fest III Reguler";
        this.hargaTiket = 500000;
    }

    @Override
    public int hitungTotalBayar() {
        return hargaTiket * jumlahTiket;
    }
}
