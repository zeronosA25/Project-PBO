package Projek;

public class VVIP extends Tiket {

    public VVIP() {
        this.namaKonser = "Motion Ime Fest III VVIP";
        this.hargaTiket = 1000000;
    }

    @Override
    public int hitungTotalBayar() {
        return hargaTiket * jumlahTiket;
    }
}
