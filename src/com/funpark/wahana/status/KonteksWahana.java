package com.funpark.wahana.status;

public class KonteksWahana {
    private StatusWahana status;

    public KonteksWahana() {
        this.status = new StatusPerbaikan();
    } // Default

    public void setStatus(StatusWahana s) {
        this.status = s;
    }

    public void cobaNaik() {
        status.handle();
    }
}