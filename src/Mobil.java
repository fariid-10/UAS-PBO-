public class Mobil extends Kendaraan {
    private int kapasitasPenumpang;
    private boolean pakaiSupir;

    public Mobil(String platNomor, String merkModel, double tarifHarian, int kapasitasPenumpang, boolean pakaiSupir) {
        super(platNomor, merkModel, tarifHarian);
        this.kapasitasPenumpang = kapasitasPenumpang;
        this.pakaiSupir = pakaiSupir;
    }

    public int getKapasitasPenumpang() { return kapasitasPenumpang; }
    public boolean isPakaiSupir() { return pakaiSupir; }

    @Override
    public double hitungTarifSewa(int jumlahHari) {
        double biayaSupir = pakaiSupir ? (150000 * jumlahHari) : 0;
        double asuransi = 25000 * jumlahHari;
        return (getTarifHarian() * jumlahHari) + biayaSupir + asuransi;
    }

    @Override
    public String getJenis() {
        return "Mobil (" + kapasitasPenumpang + "p)";
    }
}