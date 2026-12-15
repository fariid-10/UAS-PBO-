public class Motor extends Kendaraan {
    private int ccMesin;
    private boolean paketHelm;

    public Motor(String platNomor, String merkModel, double tarifHarian, int ccMesin, boolean paketHelm) {
        super(platNomor, merkModel, tarifHarian);
        this.ccMesin = ccMesin;
        this.paketHelm = paketHelm;
    }

    public int getCcMesin() { return ccMesin; }
    public boolean isPaketHelm() { return paketHelm; }

    @Override
    public double hitungTarifSewa(int jumlahHari) {
        double biayaHelm = paketHelm ? (10000 * jumlahHari) : 0;
        return (getTarifHarian() * jumlahHari) + biayaHelm;
    }

    @Override
    public String getJenis() {
        return "Motor " + ccMesin + "cc";
    }
}