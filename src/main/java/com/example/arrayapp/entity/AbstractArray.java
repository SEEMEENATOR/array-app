package com.example.arrayapp.entity;

public abstract class AbstractArray {

    private final int length;

    protected AbstractArray(int length) {
        this.length = length;
    }

    public int getLength() {
        return length;
    }
}