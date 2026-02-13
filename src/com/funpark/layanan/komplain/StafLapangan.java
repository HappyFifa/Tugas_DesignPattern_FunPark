package com.funpark.layanan.komplain;

public class StafLapangan extends HandlerKomplain {
    public void handle(String level) {
        if (level.equals("RINGAN"))
            System.out.println("   [CS] Masalah ringan, saya yang urus.");
        else if (next != null)
            next.handle(level);
    }
}