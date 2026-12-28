package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;

public class SelectionSortService implements SortService {

    @Override
    public int[] sort(IntArray array) {
        int[] values = array.toArray();

        for (int i = 0; i < values.length - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < values.length; j++) {
                if (values[j] < values[minIndex]) {
                    minIndex = j;
                }
            }

            int temp = values[minIndex];
            values[minIndex] = values[i];
            values[i] = temp;
        }

        return values;
    }
}