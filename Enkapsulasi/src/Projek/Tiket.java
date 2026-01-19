package Projek;

public abstract class Tiket extends Konser {
    protected int hargaTiket;
    protected int jumlahTiket;

    public void setJumlahTiket(int jumlahTiket) {
        this.jumlahTiket = jumlahTiket;
    }

    public int getHargaTiket() {
        return hargaTiket;
    }

    public int getJumlahTiket() {
        return jumlahTiket;
    }

    // WAJIB ada karena abstract
    public abstract int hitungTotalBayar();
}
