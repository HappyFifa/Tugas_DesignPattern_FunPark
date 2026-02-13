package com.funpark.wahana.pool;

import java.util.*;

public class PoolKereta {
    private List<Kereta> tersedia = new ArrayList<>();
    private List<Kereta> dipakai = new ArrayList<>();

    public PoolKereta(int jumlah) {
        for (int i = 1; i <= jumlah; i++)
            tersedia.add(new Kereta(i));
    }

    public Kereta pinjamKereta() {
        if (tersedia.isEmpty()) {
            System.out.println("   [!] Kereta habis! Tunggu giliran.");
            return null;
        }
        Kereta k = tersedia.remove(0);
        dipakai.add(k);
        return k;
    }
}
