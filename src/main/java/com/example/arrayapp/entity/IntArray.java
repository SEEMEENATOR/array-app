
package com.example.arrayapp.entity;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.observer.ArrayObserver;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class IntArray extends AbstractArray {

    private int[] array;

    private final List<ArrayObserver> observers = new ArrayList<>();

    public IntArray(String id, int[] array) {
        super(id, array.length);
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
            notifyObservers();
        } else {
            throw new ArrayException("Array index is out of bounds: " + index);
        }
    }

    public int[] toArray() {
        return Arrays.copyOf(array, array.length);
    }

    public void addObserver(ArrayObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(ArrayObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers() {
        for (ArrayObserver observer : observers) {
            observer.update(this);
        }
    }
}
