package com.funpark.infra.wilayah;

public class ItemWahana implements KomponenWilayah {
    private String nama;

    public ItemWahana(String n) {
        this.nama = n;
    }

    public void info() {
        System.out.println("     - Wahana: " + nama);
    }
}