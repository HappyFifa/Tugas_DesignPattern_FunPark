package com.funpark.wahana.proxy;

public class AksesAsli implements AksesWahana {
    public void masukWahana(String nama, int umur) {
        System.out.println("   --> Selamat datang " + nama + ", silakan duduk.");
    }
}