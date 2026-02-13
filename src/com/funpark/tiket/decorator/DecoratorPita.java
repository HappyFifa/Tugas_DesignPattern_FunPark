package com.funpark.tiket.decorator;

public class DecoratorPita extends DecoratorTiket {
    public DecoratorPita(PencetakTiket tiketAsli) {
        super(tiketAsli);
    }

    @Override
    public void cetak() {
        System.out.println("||||||||||||||||||||||||||||"); // Hiasan Atas
        super.cetak(); // Cetak isi tiket asli
        System.out.println("||||||||||||||||||||||||||||"); // Hiasan Bawah
    }
}