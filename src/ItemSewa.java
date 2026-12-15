public class ItemSewa {
    private Kendaraan kendaraan;
    private int lamaHari;

    public ItemSewa(Kendaraan kendaraan, int lamaHari) {
        this.kendaraan = kendaraan;
        this.lamaHari = lamaHari;
    }

    public Kendaraan getKendaraan() { return kendaraan; }
    public int getLamaHari() { return lamaHari; }

    public double hitungSubtotal() {
        // Dynamic Dispatch memanggil Mobil.hitungTarifSewa() atau Motor.hitungTarifSewa()
        return kendaraan.hitungTarifSewa(lamaHari);
    }
}