package com.funpark.infra.tema;

public class PabrikHoror implements PabrikTema {
    @Override
    public void buatSuasana() {
        System.out.println("   [Tema HOROR] Setup dimulai...");

        // Menggunakan Anonymous Class untuk implementasi Lampu & Kursi secara langsung
        Lampu lampuRedup = new Lampu() {
            public void nyala() {
                System.out.println("     -> Lampu merah kedap-kedip dinyalakan.");
            }
        };

        Kursi kursiTengkorak = new Kursi() {
            public void duduk() {
                System.out.println("     -> Kursi bentuk peti mati disiapkan.");
            }
        };

        lampuRedup.nyala();
        kursiTengkorak.duduk();
    }
}