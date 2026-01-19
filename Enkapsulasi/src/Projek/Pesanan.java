package Projek;

public class Pesanan {

    protected  String namaPembeli;
    protected  String jenisTiket;
    protected  int jumlahTiket;
    protected  int totalBayar;
    protected  String metodePembayaran;

    public Pesanan(String namaPembeli, String jenisTiket,
                   int jumlahTiket, int totalBayar,
                   String metodePembayaran) {

        this.namaPembeli = namaPembeli;
        this.jenisTiket = jenisTiket;
        this.jumlahTiket = jumlahTiket;
        this.totalBayar = totalBayar;
        this.metodePembayaran = metodePembayaran;
    }

    public String getNamaPembeli() {
        return namaPembeli;
    }

    public String getJenisTiket() {
        return jenisTiket;
    }

    public int getJumlahTiket() {
        return jumlahTiket;
    }

    public int getTotalBayar() {
        return totalBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }
    

    @Override
    public String toString() {
        return namaPembeli + " | " + jenisTiket +
               " | Jumlah: " + jumlahTiket +
               " | Total: Rp " + totalBayar +
               " | " + metodePembayaran;
    }
}
