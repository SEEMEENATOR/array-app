package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;

import java.util.Optional;

public class ArrayServiceImpl implements ArrayService {

    private final SortService bubbleSortService;
    private final SortService selectionSortService;
    private final SortService quickSortService;

    public ArrayServiceImpl(
            SortService bubbleSortService,
            SortService selectionSortService,
            SortService quickSortService) {
        this.bubbleSortService = bubbleSortService;
        this.selectionSortService = selectionSortService;
        this.quickSortService = quickSortService;
    }

    @Override
    public Optional<Integer> findMin(IntArray array) {
        int[] values = array.toArray();

        if (values.length > 0) {
            int min = values[0];

            for (int element : values) {
                if (element < min) {
                    min = element;
                }
            }

            return Optional.of(min);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Integer> findMax(IntArray array) {
        int[] values = array.toArray();

        if (values.length > 0) {
            int max = values[0];

            for (int element : values) {
                if (element > max) {
                    max = element;
                }
            }

            return Optional.of(max);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Integer> sum(IntArray array) {
        int sum = 0;

        for (int value : array.toArray()) {
            sum += value;
        }

        return Optional.of(sum);
    }

    @Override
    public Optional<Double> average(IntArray array) {
        int length = array.getLength();

        if (length > 0) {
            int sum = sum(array).get();
            return Optional.of((double) sum / length);
        } else {
            return Optional.empty();
        }
    }

    @Override
    public int[] sortBubble(IntArray array) {
        return bubbleSortService.sort(array);
    }

    @Override
    public int[] sortSelection(IntArray array) {
        return selectionSortService.sort(array);
    }

    @Override
    public int[] sortQuick(IntArray array) {
        return quickSortService.sort(array);
    }
}