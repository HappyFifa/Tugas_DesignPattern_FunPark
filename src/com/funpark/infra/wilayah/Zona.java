package com.funpark.infra.wilayah;

import java.util.*;

public class Zona implements KomponenWilayah {
    private String nama;
    private List<KomponenWilayah> isi = new ArrayList<>();

    public Zona(String n) {
        this.nama = n;
    }

    public void tambah(KomponenWilayah k) {
        isi.add(k);
    }

    public void info() {
        System.out.println("   [Zona] " + nama);
        for (KomponenWilayah k : isi)
            k.info();
    }
}