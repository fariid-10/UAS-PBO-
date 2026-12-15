import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class TransaksiSewa implements CetakInvoice {
    private String kodeBooking;
    private Penyewa penyewa;
    private List<ItemSewa> daftarItem;
    private StrategiTarif strategiTarif;
    private LocalDateTime waktuSewa;
    private boolean selesai;

    public TransaksiSewa(String kodeBooking, Penyewa penyewa, StrategiTarif strategiTarif) {
        this.kodeBooking = kodeBooking;
        this.penyewa = penyewa;
        this.strategiTarif = strategiTarif;
        this.daftarItem = new ArrayList<>();
        this.waktuSewa = LocalDateTime.now();
        this.selesai = false;
    }

    public void tambahUnit(Kendaraan kendaraan, int lamaHari) {
        if (!kendaraan.isTersedia()) {
            throw new IllegalStateException("Unit " + kendaraan.getPlatNomor() + " sedang disewa!");
        }
        kendaraan.setTersedia(false);
        daftarItem.add(new ItemSewa(kendaraan, lamaHari));
    }

    public void selesaikanPengembalian() {
        for (ItemSewa item : daftarItem) {
            item.getKendaraan().setTersedia(true);
        }
        this.selesai = true;
    }

    public double hitungSubtotal() {
        double sum = 0;
        for (ItemSewa item : daftarItem) {
            sum += item.hitungSubtotal();
        }
        return sum;
    }

    public double hitungGrandTotal() {
        return strategiTarif.hitungTotalAkhir(hitungSubtotal());
    }

    public String getKodeBooking() { return kodeBooking; }
    public Penyewa getPenyewa() { return penyewa; }
    public List<ItemSewa> getDaftarItem() { return daftarItem; }
    public boolean isSelesai() { return selesai; }

    @Override
    public void cetak() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
        System.out.println("\n=======================================================");
        System.out.println("            NUSANTARA RENT & GARAGE INVOICE            ");
        System.out.println("=======================================================");
        System.out.println("Kode Booking : " + kodeBooking);
        System.out.println("Tanggal      : " + waktuSewa.format(fmt));
        System.out.println("Penyewa      : " + penyewa.getNama() + " (NIK: " + penyewa.getNik() + ")");
        System.out.println("Skema Tarif  : " + strategiTarif.getNamaSkema());
        System.out.println("-------------------------------------------------------");
        for (ItemSewa item : daftarItem) {
            System.out.printf("%-22s (%d hari)   Rp%,12.0f%n",
                    item.getKendaraan().getMerkModel(), item.getLamaHari(), item.hitungSubtotal());
        }
        System.out.println("-------------------------------------------------------");
        System.out.printf("Subtotal Dasar               : Rp%,12.0f%n", hitungSubtotal());
        System.out.printf("TOTAL TAGIHAN                : Rp%,12.0f%n", hitungGrandTotal());
        System.out.println("=======================================================\n");
    }
}