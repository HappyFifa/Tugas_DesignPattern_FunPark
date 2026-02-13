package com.funpark.tiket.decorator;

public abstract class DecoratorTiket implements PencetakTiket {
    protected PencetakTiket tiketAsli;

    public DecoratorTiket(PencetakTiket tiketAsli) {
        this.tiketAsli = tiketAsli;
    }

    public void cetak() {
        tiketAsli.cetak();
    }
}