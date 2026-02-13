package com.funpark.tiket.strategi;

public class HargaNormal implements StrategiHarga {
    @Override
    public double hitungHarga(double hargaDasar) {
        return hargaDasar;
    }
}