package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;

public class QuickSortService implements SortService {

    @Override
    public int[] sort(IntArray array) {
        int[] values = array.toArray();
        quickSort(values, 0, values.length - 1);
        return values;
    }

    private void quickSort(int[] values, int low, int high) {
        if (low < high) {
            int pivot = values[high];
            int i = low - 1;

            for (int j = low; j < high; j++) {
                if (values[j] <= pivot) {
                    i++;

                    int temp = values[i];
                    values[i] = values[j];
                    values[j] = temp;
                }
            }

            int temp = values[i + 1];
            values[i + 1] = values[high];
            values[high] = temp;

            int pivotIndex = i + 1;

            quickSort(values, low, pivotIndex - 1);
            quickSort(values, pivotIndex + 1, high);
        }
    }
}
