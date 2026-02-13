package com.funpark.tiket.strategi;

public class HargaLibur implements StrategiHarga {
    @Override
    public double hitungHarga(double hargaDasar) {
        return hargaDasar * 1.5; // Naik 50%
    }
}
