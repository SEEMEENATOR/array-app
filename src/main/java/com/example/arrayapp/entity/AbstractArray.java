package com.example.arrayapp.entity;

public abstract class AbstractArray {

    private final String id;
    private final int length;

    protected AbstractArray(String id, int length) {
        this.id = id;
        this.length = length;
    }

    public String getId() {
        return id;
    }

    public int getLength() {
        return length;
    }
}