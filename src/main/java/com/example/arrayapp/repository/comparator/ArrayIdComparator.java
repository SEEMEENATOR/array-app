package com.example.arrayapp.repository.comparator;

import com.example.arrayapp.entity.IntArray;

import java.util.Comparator;

public class ArrayIdComparator implements Comparator<IntArray> {

    @Override
    public int compare(IntArray first, IntArray second) {
        return first.getId().compareTo(second.getId());
    }
}