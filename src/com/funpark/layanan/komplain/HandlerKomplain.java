package com.funpark.layanan.komplain;

public abstract class HandlerKomplain {
    protected HandlerKomplain next;

    public void setNext(HandlerKomplain n) {
        this.next = n;
    }

    public abstract void handle(String level);
}