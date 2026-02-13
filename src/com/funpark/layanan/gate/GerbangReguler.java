package com.funpark.layanan.gate;

public class GerbangReguler extends Gerbang {
    public GerbangReguler(Scanner s) {
        super(s);
    }

    public void masuk() {
        System.out.print("   [Gerbang] ");
        scanner.scan();
        System.out.println(" Silakan Masuk.");
    }
}