package com.funpark.infra.kontrol;

public class PerintahMatikan implements Perintah {
    @Override
    public void eksekusi() {
        System.out.println("   [Command] SISTEM LISTRIK: OFF (Dimatikan demi keamanan).");
    }
}