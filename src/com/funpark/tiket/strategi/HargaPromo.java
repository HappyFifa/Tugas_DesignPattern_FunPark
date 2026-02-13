package com.funpark.tiket.strategi;

public class HargaPromo implements StrategiHarga {
    @Override
    public double hitungHarga(double hargaDasar) {
        // Diskon 20% dari harga dasar
        return hargaDasar * 0.8;
    }
}