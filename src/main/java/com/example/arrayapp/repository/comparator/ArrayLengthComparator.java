package com.example.arrayapp.repository.comparator;

import com.example.arrayapp.entity.IntArray;

import java.util.Comparator;

public class ArrayLengthComparator implements Comparator<IntArray> {

    @Override
    public int compare(IntArray first, IntArray second) {
        return Integer.compare(first.getLength(), second.getLength());
    }
}