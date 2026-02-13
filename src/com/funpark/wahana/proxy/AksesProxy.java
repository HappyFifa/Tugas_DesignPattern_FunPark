package com.funpark.wahana.proxy;

public class AksesProxy implements AksesWahana {
    private AksesAsli aksesAsli = new AksesAsli();

    public void masukWahana(String nama, int umur) {
        if (umur < 12)
            System.out.println("   [Proxy] DITOLAK: Maaf " + nama + ", umur minimal 12 tahun.");
        else
            aksesAsli.masukWahana(nama, umur);
    }
}