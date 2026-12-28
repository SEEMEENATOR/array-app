package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;

public class BubbleSortService implements SortService {

    @Override
    public int[] sort(IntArray array) {
        int[] values = array.toArray();

        for (int i = 0; i < values.length - 1; i++) {
            for (int j = 0; j < values.length - 1 - i; j++) {
                if (values[j] > values[j + 1]) {
                    int temp = values[j];
                    values[j] = values[j + 1];
                    values[j + 1] = temp;
                }
            }
        }

        return values;
    }
}
