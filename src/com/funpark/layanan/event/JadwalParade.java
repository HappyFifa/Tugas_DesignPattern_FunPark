package com.funpark.layanan.event;

public class JadwalParade implements Cloneable {
    private String nama;
    private String jam;

    public JadwalParade(String n, String j) {
        this.nama = n;
        this.jam = j;
    }

    public void setJam(String j) {
        this.jam = j;
    }

    public void info() {
        System.out.println("   [Event] " + nama + " pukul " + jam);
    }

    @Override
    public JadwalParade clone() {
        try {
            return (JadwalParade) super.clone();
        } catch (CloneNotSupportedException e) {
            return null;
        }
    }
}