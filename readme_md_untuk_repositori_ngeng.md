# 🚗 NGENG — Aplikasi Manajemen Penyewaan & Armada Kendaraan

**NGENG** adalah aplikasi berbasis *Java Console (CLI)* yang dirancang untuk mensimulasikan dan mengelola proses operasional penyewaan kendaraan (mobil dan motor) serta manajemen armada secara terintegrasi dengan sistem **tarif dinamis**.

Proyek ini disusun sebagai **Project Akhir Ujian Akhir Semester (UAS) — Praktikum Pemrograman Berbasis Objek (PBO)** di Politeknik Elektronika Negeri Surabaya (PENS).

## 🎥 Video Demo & Penjelasan Sistem

Tonton demonstrasi jalannya program serta penjelasan lengkap mengenai arsitektur UML Class Diagram melalui tautan YouTube berikut:

👉 [**Tonton Video Demo Aplikasi NGENG di YouTube**](https://youtu.be/ibIyueAk57M?si=suA2RK32JqIdaJpA)

## ✨ Fitur & Alur Bisnis Utama

Aplikasi ini mengintegrasikan tiga alur operasional utama penyewaan kendaraan:

1. **Manajemen Armada & Pendaftaran Unit (`Alur 1`)**

   * Menampilkan katalog seluruh armada kendaraan beserta status ketersediaannya secara *real-time* (`TERSEDIA` atau `DISEWA`).

   * Mendaftarkan unit **Mobil** maupun **Motor** baru ke dalam sistem penyimpanan terpusat.

2. **Transaksi Penyewaan & Tarif Dinamis (`Alur 2`)**

   * Pencatatan identitas pelanggan (`NIK` dan `Nama`).

   * Penentuan skema tarif otomatis berdasarkan hari pemesanan:

     * **Tarif Weekday (Reguler):** Diskon otomatis `10%` untuk transaksi dengan subtotal minimal `Rp1.000.000`.

     * **Tarif Weekend / High Season:** Penambahan biaya (*surcharge*) sebesar `15%`.

   * Mendukung penyewaan *multi-unit* dalam satu kode booking, validasi ketersediaan stok, serta pencetakan struk/invoice transaksi.

3. **Pengembalian Unit & Laporan Pendapatan (`Alur 3`)**

   * Rekapitulasi seluruh riwayat booking (`AKTIF` & `SELESAI`) beserta akumulasi total pendapatan.

   * Pemrosesan pengembalian kendaraan berdasarkan **Kode Booking** yang otomatis memulihkan status unit menjadi `TERSEDIA`.

## 🏗️ Arsitektur & Konsep PBO

Seluruh arsitektur perangkat lunak dibangun menggunakan **14 berkas sumber** (**3 Interface**, **1 Abstract Class**, dan **10 Concrete Class**) yang menerapkan pilar-pilar utama *Object-Oriented Programming*:

| Konsep PBO | Implementasi pada Proyek | Deskripsi Peran | 
| ----- | ----- | ----- | 
| **Encapsulation** | Seluruh 14 Class / Interface | Seluruh atribut menggunakan modifier `private` dengan akses *getter/setter* serta validasi nilai input. | 
| **Inheritance** | `Kendaraan` $\rightarrow$ `Mobil`, `Motor` | Pewarisan atribut umum (`platNomor`, `merkModel`, `tarifHarian`, `tersedia`) ke subkelas spesifik. | 
| **Abstract Class** | `Kendaraan` | Kerangka dasar armada yang mendeklarasikan metode abstrak `hitungTarifSewa()` dan `getJenis()`. | 
| **Interface** | `DapatDisewa`, `CetakInvoice`, `StrategiTarif` | Kontrak perilaku ketersediaan aset, pencetakan dokumen invoice, dan algoritma tarif. | 
| **Polymorphism** | `ItemSewa.hitungSubtotal()` | *Dynamic Dispatch* mengeksekusi perhitungan tarif spesifik `Mobil` atau `Motor` saat *runtime*. | 
| **Design Patterns** | **Singleton** & **Strategy** | `GarageManager` sebagai pusat data armada tunggal; `StrategiTarif` untuk pertukaran skema harga dinamis. | 
| **Relationships** | *Composition, Aggregation, Association* | *Composition* pada `TransaksiSewa`–`ItemSewa`; *Aggregation* pada `GarageManager`–`Kendaraan`. | 

## 📂 Struktur Direktori

```
NgengApp/
├── DapatDisewa.java       # Interface kontrak ketersediaan unit
├── CetakInvoice.java      # Interface kontrak pencetakan struk
├── StrategiTarif.java     # Interface Strategy Pattern untuk skema harga
├── TarifReguler.java      # Concrete Strategy: Tarif hari kerja (Weekday)
├── TarifWeekend.java      # Concrete Strategy: Tarif akhir pekan (Weekend)
├── Kendaraan.java         # Abstract Class induk seluruh unit kendaraan
├── Mobil.java             # Subclass kendaraan roda empat (opsi supir & asuransi)
├── Motor.java             # Subclass kendaraan roda dua (opsi paket helm)
├── Penyewa.java           # Entitas pelanggan penyewa
├── ItemSewa.java          # Detail item kendaraan & durasi dalam transaksi
├── TransaksiSewa.java     # Agregator transaksi, kalkulasi total & cetak invoice
├── GarageManager.java     # Singleton pengelola katalog armada
├── RentalService.java     # Service layer pengelola booking, pengembalian & laporan
└── Main.java              # Driver program utama berbasis CLI
```

## 🚀 Cara Menjalankan Aplikasi

1. **Clone repositori ini:**

   ```
   git clone https://github.com/username-kamu/ngeng-rental-app.git
   cd ngeng-rental-app
   ```

2. **Kompilasi seluruh berkas Java:**

   ```
   javac *.java
   ```

3. **Jalankan program utama:**

   ```
   java Main
   ```

## 👤 Informasi Penyusun

* **Nama:** Muhammad Fariid Maulana

* **NRP:** 3125600055

* **Program Studi:** D-IV Teknik Informatika — Politeknik Elektronika Negeri Surabaya (PENS)

* **Dosen Pengajar:** Grezio Arifiyan P, S.Kom, M.Kom