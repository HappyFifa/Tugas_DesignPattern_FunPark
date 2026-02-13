package com.funpark.wahana.pool;

public class Kereta {
    private int id;
    public Kereta(int id) { this.id = id; }
    public void jalan() { System.out.println("   --> [Pool] Kereta No." + id + " meluncur... Wushhh!"); }
}