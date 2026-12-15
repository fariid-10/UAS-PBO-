public abstract class Kendaraan implements DapatDisewa {
    private String platNomor;
    private String merkModel;
    private double tarifHarian;
    private boolean tersedia;

    public Kendaraan(String platNomor, String merkModel, double tarifHarian) {
        this.platNomor = platNomor;
        this.merkModel = merkModel;
        setTarifHarian(tarifHarian);
        this.tersedia = true;
    }

    public String getPlatNomor() { return platNomor; }
    public String getMerkModel() { return merkModel; }
    public double getTarifHarian() { return tarifHarian; }

    public void setTarifHarian(double tarifHarian) {
        if (tarifHarian <= 0) throw new IllegalArgumentException("Tarif harus lebih dari 0");
        this.tarifHarian = tarifHarian;
    }

    @Override
    public boolean isTersedia() { return tersedia; }

    @Override
    public void setTersedia(boolean tersedia) { this.tersedia = tersedia; }

    // Polymorphic method (Dynamic Dispatch)
    public abstract double hitungTarifSewa(int jumlahHari);
    public abstract String getJenis();

    @Override
    public String toString() {
        String status = tersedia ? "TERSEDIA" : "DISEWA";
        return String.format("[%-10s] %-22s | %-8s | Rp%,10.0f/hari | %s",
                platNomor, merkModel, getJenis(), tarifHarian, status);
    }
}