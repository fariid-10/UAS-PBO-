import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static GarageManager garage = GarageManager.getInstance();
    private static RentalService rentalService = new RentalService();

    public static void main(String[] args) {
        boolean aktif = true;
        while (aktif) {
            System.out.println("\n=============================================");
            System.out.println("   SISTEM RENTAL KENDARAAN NUSANTARA GARAGE  ");
            System.out.println("=============================================");
            System.out.println("1. [Alur 1] Manajemen Armada & Tambah Unit");
            System.out.println("2. [Alur 2] Buat Transaksi Penyewaan");
            System.out.println("3. [Alur 3] Pengembalian Unit & Laporan");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");

            String pilih = scanner.nextLine();
            switch (pilih) {
                case "1": alurManajemenArmada(); break;
                case "2": alurTransaksiSewa(); break;
                case "3": alurPengembalianDanLaporan(); break;
                case "0": aktif = false; break;
                default: System.out.println("Menu tidak tersedia.");
            }
        }
        System.out.println("Aplikasi ditutup.");
    }

    // ALUR BISNIS 1: Manajemen Armada
    private static void alurManajemenArmada() {
        garage.tampilkanSemuaArmada();
        System.out.print("\nTambah unit armada baru? (y/n): ");
        if (!scanner.nextLine().equalsIgnoreCase("y")) return;

        System.out.print("Jenis Kendaraan (1=Mobil, 2=Motor): ");
        String jenis = scanner.nextLine();
        System.out.print("Plat Nomor: ");
        String plat = scanner.nextLine();
        System.out.print("Merk & Model: ");
        String merk = scanner.nextLine();
        System.out.print("Tarif Dasar per Hari: ");
        double tarif = Double.parseDouble(scanner.nextLine());

        if (jenis.equals("1")) {
            System.out.print("Kapasitas Penumpang: ");
            int kursi = Integer.parseInt(scanner.nextLine());
            System.out.print("Termasuk Supir? (y/n): ");
            boolean supir = scanner.nextLine().equalsIgnoreCase("y");
            garage.tambahArmada(new Mobil(plat, merk, tarif, kursi, supir));
        } else {
            System.out.print("Kapasitas Mesin (CC): ");
            int cc = Integer.parseInt(scanner.nextLine());
            System.out.print("Paket 2 Helm & Jas Hujan? (y/n): ");
            boolean helm = scanner.nextLine().equalsIgnoreCase("y");
            garage.tambahArmada(new Motor(plat, merk, tarif, cc, helm));
        }
        System.out.println("Armada baru berhasil didaftarkan!");
    }

    // ALUR BISNIS 2: Penyewaan Kendaraan
    private static void alurTransaksiSewa() {
        System.out.print("\nNama Penyewa: ");
        String nama = scanner.nextLine();
        System.out.print("NIK Penyewa: ");
        String nik = scanner.nextLine();
        System.out.print("Apakah sewa untuk Weekend / Libur Nasional? (y/n): ");
        boolean isWeekend = scanner.nextLine().equalsIgnoreCase("y");

        Penyewa penyewa = new Penyewa(nik, nama);
        TransaksiSewa trx = rentalService.buatTransaksi(penyewa, isWeekend);

        boolean lanjut = true;
        while (lanjut) {
            garage.tampilkanSemuaArmada();
            System.out.print("Masukkan Plat Nomor unit (atau 'selesai' untuk cetak invoice): ");
            String plat = scanner.nextLine();
            if (plat.equalsIgnoreCase("selesai")) {
                lanjut = false;
                continue;
            }

            Kendaraan unit = garage.cariByPlat(plat);
            if (unit == null) {
                System.out.println("Plat nomor tidak ditemukan.");
                continue;
            }

            System.out.print("Lama sewa (hari): ");
            int hari = Integer.parseInt(scanner.nextLine());
            try {
                trx.tambahUnit(unit, hari);
                System.out.println("Unit berhasil dimasukkan ke daftar sewa.");
            } catch (IllegalStateException e) {
                System.out.println("GAGAL: " + e.getMessage());
            }
        }

        if (!trx.getDaftarItem().isEmpty()) {
            rentalService.konfirmasiSewa(trx);
        } else {
            System.out.println("Transaksi dibatalkan.");
        }
    }

    // ALUR BISNIS 3: Pengembalian Unit & Laporan
    private static void alurPengembalianDanLaporan() {
        rentalService.cetakLaporanPendapatan();
        System.out.print("\nMasukkan Kode Booking untuk pengembalian unit (atau Enter untuk lewati): ");
        String kode = scanner.nextLine();
        if (!kode.isEmpty()) {
            if (rentalService.prosesPengembalian(kode)) {
                System.out.println("Unit pada booking " + kode.toUpperCase() + " telah dikembalikan dan siap disewa kembali!");
            } else {
                System.out.println("Kode booking tidak ditemukan atau sudah selesai.");
            }
        }
    }
}