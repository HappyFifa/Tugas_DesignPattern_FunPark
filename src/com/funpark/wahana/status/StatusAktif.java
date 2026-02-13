package com.funpark.wahana.status;

public class StatusAktif implements StatusWahana {
    public void handle() {
        System.out.println("   [Status: AKTIF] Silakan masuk, wahana aman.");
    }
}