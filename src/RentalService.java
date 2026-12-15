import java.util.ArrayList;
import java.util.List;

public class RentalService {
    private List<TransaksiSewa> daftarTransaksi = new ArrayList<>();
    private int urutanBooking = 1;

    public TransaksiSewa buatTransaksi(Penyewa penyewa, boolean isWeekend) {
        String kode = String.format("BKG-%03d", urutanBooking++);
        StrategiTarif strategi = isWeekend ? new TarifWeekend() : new TarifReguler();
        return new TransaksiSewa(kode, penyewa, strategi);
    }

    public void konfirmasiSewa(TransaksiSewa trx) {
        if (!trx.getDaftarItem().isEmpty()) {
            daftarTransaksi.add(trx);
            trx.cetak();
        }
    }

    public boolean prosesPengembalian(String kodeBooking) {
        for (TransaksiSewa trx : daftarTransaksi) {
            if (trx.getKodeBooking().equalsIgnoreCase(kodeBooking.trim()) && !trx.isSelesai()) {
                trx.selesaikanPengembalian();
                return true;
            }
        }
        return false;
    }

    public void cetakLaporanPendapatan() {
        System.out.println("\n=== LAPORAN TRANSAKSI & PENDAPATAN ===");
        if (daftarTransaksi.isEmpty()) {
            System.out.println("Belum ada data penyewaan.");
            return;
        }
        double totalPendapatan = 0;
        for (TransaksiSewa trx : daftarTransaksi) {
            String status = trx.isSelesai() ? "SELESAI" : "AKTIF";
            System.out.printf("%s | %-15s | Status: %-7s | Total: Rp%,12.0f%n",
                    trx.getKodeBooking(), trx.getPenyewa().getNama(), status, trx.hitungGrandTotal());
            totalPendapatan += trx.hitungGrandTotal();
        }
        System.out.println("--------------------------------------------------------");
        System.out.printf("Total Booking    : %d%n", daftarTransaksi.size());
        System.out.printf("Total Pendapatan : Rp%,12.0f%n", totalPendapatan);
    }
}