package com.funpark.tiket.builder;

import com.funpark.tiket.strategi.StrategiHarga;
import com.funpark.tiket.decorator.PencetakTiket; // Import Interface baru

// IMPLEMENTS PencetakTiket
public class Tiket implements PencetakTiket {
    private String namaPengunjung;
    private String tipe;
    private boolean asuransi;
    private boolean makanSiang;
    private StrategiHarga strategiHarga;

    public Tiket(TiketBuilder builder) {
        this.namaPengunjung = builder.namaPengunjung;
        this.tipe = builder.tipe;
        this.asuransi = builder.asuransi;
        this.makanSiang = builder.makanSiang;
        this.strategiHarga = builder.strategiHarga;
    }

    // UBAH NAMA METHOD JADI @Override cetak()
    @Override
    public void cetak() {
        double hargaDasar = 100000;
        double hargaFinal = strategiHarga.hitungHarga(hargaDasar);

        System.out.println("|  TIKET FUNPARK: " + tipe.toUpperCase());
        System.out.println("|  Nama  : " + namaPengunjung);
        System.out.println("|  Fitur : " + (asuransi ? "+Asuransi " : "") + (makanSiang ? "+Makan" : ""));
        System.out.println("|  Total : Rp " + (long) hargaFinal);
    }
}