public class TarifReguler implements StrategiTarif {
    @Override
    public double hitungTotalAkhir(double subtotal) {
        // Diskon 10% jika total sewa >= Rp1.000.000 pada hari biasa
        return subtotal >= 1000000 ? subtotal * 0.90 : subtotal;
    }

    @Override
    public String getNamaSkema() {
        return "Tarif Weekday (Diskon 10% min. Rp1.000.000)";
    }
}