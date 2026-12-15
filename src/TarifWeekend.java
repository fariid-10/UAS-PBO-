public class TarifWeekend implements StrategiTarif {
    @Override
    public double hitungTotalAkhir(double subtotal) {
        // Surcharge akhir pekan 15%
        return subtotal * 1.15;
    }

    @Override
    public String getNamaSkema() {
        return "Tarif Weekend / High Season (+15%)";
    }
}