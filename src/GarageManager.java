import java.util.ArrayList;
import java.util.List;

public class GarageManager {
    private static GarageManager instance;
    private List<Kendaraan> daftarArmada;

    private GarageManager() {
        daftarArmada = new ArrayList<>();
        muatArmadaAwal();
    }

    public static GarageManager getInstance() {
        if (instance == null) {
            instance = new GarageManager();
        }
        return instance;
    }

    private void muatArmadaAwal() {
        daftarArmada.add(new Mobil("L 1234 AB", "Toyota Avanza", 350000, 7, false));
        daftarArmada.add(new Mobil("L 5678 CD", "Innova Reborn + Supir", 550000, 7, true));
        daftarArmada.add(new Motor("W 4321 XY", "Honda Vario 160", 90000, 160, true));
        daftarArmada.add(new Motor("W 8765 ZZ", "Yamaha NMAX", 120000, 155, true));
    }

    public void tambahArmada(Kendaraan k) {
        daftarArmada.add(k);
    }

    public Kendaraan cariByPlat(String plat) {
        for (Kendaraan k : daftarArmada) {
            if (k.getPlatNomor().equalsIgnoreCase(plat.trim())) {
                return k;
            }
        }
        return null;
    }

    public void tampilkanSemuaArmada() {
        System.out.println("\n--- DAFTAR ARMADA KENDARAAN ---");
        for (Kendaraan k : daftarArmada) {
            System.out.println(k);
        }
    }
}