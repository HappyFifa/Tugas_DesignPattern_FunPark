package com.funpark.layanan.gate;

public class ScannerNFC implements Scanner {
    @Override
    public void scan() {
        System.out.print("Scan NFC (Tempel Gelang)... TING!");
    }
}