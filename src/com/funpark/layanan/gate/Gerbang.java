package com.funpark.layanan.gate;

public abstract class Gerbang {
    protected Scanner scanner;

    public Gerbang(Scanner s) {
        this.scanner = s;
    }

    public abstract void masuk();
}