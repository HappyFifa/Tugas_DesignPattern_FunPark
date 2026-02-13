package com.funpark.wahana.status;

public class StatusPerbaikan implements StatusWahana {
    public void handle() {
        System.out.println("   [Status: MAINTENANCE] Maaf, wahana sedang diperbaiki.");
    }
}