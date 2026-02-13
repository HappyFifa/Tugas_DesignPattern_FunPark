package com.funpark.tiket.builder;

import com.funpark.tiket.strategi.*;

public class TiketBuilder {
    public String namaPengunjung;
    public String tipe = "Reguler";
    public boolean asuransi = false;
    public boolean makanSiang = false;
    public StrategiHarga strategiHarga = new HargaNormal();

    public TiketBuilder(String nama) {
        this.namaPengunjung = nama;
    }

    public TiketBuilder setTipe(String tipe) {
        this.tipe = tipe;
        return this;
    }

    public TiketBuilder tambahAsuransi() {
        this.asuransi = true;
        return this;
    }

    public TiketBuilder tambahMakan() {
        this.makanSiang = true;
        return this;
    }

    public TiketBuilder setStrategi(StrategiHarga strategi) {
        this.strategiHarga = strategi;
        return this;
    }

    public Tiket build() {
        return new Tiket(this);
    }
}