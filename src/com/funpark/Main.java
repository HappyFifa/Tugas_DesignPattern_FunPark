package com.funpark;

// IMPORT SEMUA PACKAGE DARI 4 MODUL
import com.funpark.tiket.builder.*;
import com.funpark.tiket.strategi.*;
import com.funpark.tiket.decorator.*;
import com.funpark.wahana.pool.*;
import com.funpark.wahana.status.*;
import com.funpark.wahana.proxy.*;
import com.funpark.infra.tema.*;
import com.funpark.infra.wilayah.*;
import com.funpark.infra.kontrol.*;
import com.funpark.layanan.event.*;
import com.funpark.layanan.gate.*;
import com.funpark.layanan.komplain.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("            SISTEM MANAJEMEN FUNPARK              ");
        System.out.println("   Total: 12 Design Patterns Terimplementasi      ");
        System.out.println("=================================================\n");

        // ---------------------------------------------------------
        // BAGIAN 1: MODUL TIKET (ORANG KE-1)
        // Pattern: Builder, Strategy, Decorator
        // ---------------------------------------------------------
        System.out.println("1. [MODULE TIKET] - Builder, Strategy, Decorator");

        // A. Builder & Strategy (Bikin Tiket Dasar)
        // Tiket ini sekarang implement interface 'PencetakTiket'
        PencetakTiket tiketPolos = new TiketBuilder("Budi Santoso")
                .setTipe("VIP")
                .tambahMakan()
                .setStrategi(new HargaLibur()) // Strategy: Harga Naik
                .build();

        // B. Decorator (Membungkus Tiket dengan Hiasan Pita)
        PencetakTiket tiketCantik = new DecoratorPita(tiketPolos);

        // C. Cetak Hasil (Akan keluar pita + isi tiket)
        System.out.println("   --- Cetak Tiket dengan Hiasan ---");
        tiketCantik.cetak();

        // ---------------------------------------------------------
        // BAGIAN 2: MODUL WAHANA (ORANG KE-2)
        // Pattern: Proxy, State, Object Pool
        // ---------------------------------------------------------
        System.out.println("\n2. [MODULE WAHANA] - Proxy, State, Object Pool");

        // A. Proxy Pattern (Keamanan Pintu Masuk)
        System.out.println("   --- Cek Akses Pintu Masuk (Proxy) ---");
        AksesWahana securityGate = new AksesProxy();
        securityGate.masukWahana("Adik Tono", 10); // Ditolak (< 12 th)
        securityGate.masukWahana("Kakak Rina", 17); // Diterima

        // B. State Pattern (Status Wahana)
        System.out.println("\n   --- Cek Status Roller Coaster (State) ---");
        KonteksWahana rollerCoaster = new KonteksWahana();

        System.out.print("   Coba naik saat maintenance: ");
        rollerCoaster.cobaNaik(); // Gagal

        System.out.println("   [Teknisi] Memperbaiki wahana... Selesai.");
        rollerCoaster.setStatus(new StatusAktif()); // Ubah state

        System.out.print("   Coba naik saat aktif: ");
        rollerCoaster.cobaNaik(); // Berhasil

        // C. Object Pool Pattern (Manajemen Kereta)
        System.out.println("\n   --- Manajemen Kereta (Object Pool) ---");
        PoolKereta pool = new PoolKereta(2); // Kapasitas 2 kereta

        Kereta k1 = pool.pinjamKereta(); // Pinjam 1
        if (k1 != null)
            k1.jalan();

        Kereta k2 = pool.pinjamKereta(); // Pinjam 2
        if (k2 != null)
            k2.jalan();

        pool.pinjamKereta(); // Pinjam 3 (Habis/Antri)

        // ---------------------------------------------------------
        // BAGIAN 3: MODUL INFRASTRUKTUR (ORANG KE-3)
        // Pattern: Abstract Factory, Command, Composite
        // ---------------------------------------------------------
        System.out.println("\n3. [MODULE INFRASTRUKTUR] - Factory, Command, Composite");

        // A. Abstract Factory (Tema Zona)
        System.out.println("   --- Dekorasi Tema (Abstract Factory) ---");
        PabrikTema temaFantasi = new PabrikFantasi();
        temaFantasi.buatSuasana(); // Lampu & Kursi Fantasi

        PabrikTema temaHoror = new PabrikHoror();
        temaHoror.buatSuasana(); // Lampu & Kursi Seram

        // B. Command Pattern (Panel Listrik)
        System.out.println("\n   --- Panel Kontrol Listrik (Command) ---");
        PanelKontrol remote = new PanelKontrol();

        remote.tekan(new PerintahNyalakan()); // ON
        remote.tekan(new PerintahMatikan()); // OFF

        // C. Composite Pattern (Struktur Wilayah)
        System.out.println("\n   --- Struktur Wilayah (Composite) ---");
        Zona zonaUtama = new Zona("Zona Petualangan");
        Zona subZonaAir = new Zona("Area Waterpark");

        subZonaAir.tambah(new ItemWahana("Prosotan Raksasa"));
        subZonaAir.tambah(new ItemWahana("Kolam Arus"));

        zonaUtama.tambah(new ItemWahana("Rumah Hantu"));
        zonaUtama.tambah(subZonaAir); // Zona di dalam Zona

        zonaUtama.info(); // Menampilkan struktur pohon (Tree)

        // ---------------------------------------------------------
        // BAGIAN 4: MODUL LAYANAN (ORANG KE-4)
        // Pattern: Prototype, Bridge, Chain of Responsibility
        // ---------------------------------------------------------
        System.out.println("\n4. [MODULE LAYANAN] - Prototype, Bridge, Chain of Resp");

        // A. Prototype Pattern (Clone Jadwal)
        System.out.println("   --- Jadwal Parade (Prototype) ---");
        JadwalParade jadwalPagi = new JadwalParade("Parade Bunga", "09:00 WIB");
        JadwalParade jadwalSore = jadwalPagi.clone(); // Clone objek
        jadwalSore.setJam("16:00 WIB");

        jadwalPagi.info();
        jadwalSore.info();

        // B. Bridge Pattern (Scanner Gerbang)
        System.out.println("\n   --- Sistem Gerbang (Bridge) ---");
        Gerbang g1 = new GerbangReguler(new ScannerBarcode());
        g1.masuk(); // Scan Barcode

        Gerbang g2 = new GerbangReguler(new ScannerNFC());
        g2.masuk(); // Scan NFC

        // C. Chain of Responsibility (Komplain)
        System.out.println("\n   --- Penanganan Komplain (Chain of Resp) ---");
        HandlerKomplain staf = new StafLapangan();
        HandlerKomplain manajer = new Manajer();

        staf.setNext(manajer); // Chain: Staf -> Manajer

        System.out.print("   Kasus 1 (Dompet hilang): ");
        staf.handle("RINGAN");

        System.out.print("   Kasus 2 (Kecelakaan wahana): ");
        staf.handle("BERAT"); // Staf lempar ke Manajer

        System.out.println("\n=================================================");
        System.out.println("   DEMO SELESAI - SEMUA SYARAT TUGAS TERPENUHI");
        System.out.println("=================================================");
    }
}