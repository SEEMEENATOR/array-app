package com.example.arrayapp.entity;

import com.example.arrayapp.exception.ArrayException;

import java.util.Arrays;

public class IntArray extends AbstractArray {

    private int[] array;

    public IntArray(int[] array) {
        super(array.length);
        this.array = Arrays.copyOf(array, array.length);
    }

    public int getElement(int index) throws ArrayException {
        if (index >= 0 && index < array.length) {
            return array[index];
        } else {
            throw new ArrayException("Array index is out of bounds: " + index);
        }
    }

    public void setElement(int index, int value) throws ArrayException {
        if (index >= 0 && index < array.length) {
            array[index] = value;
        } else {
            throw new ArrayException("Array index is out of bounds: " + index);
        }
    }

    public int[] toArray() {
        return Arrays.copyOf(array, array.length);
    }
}