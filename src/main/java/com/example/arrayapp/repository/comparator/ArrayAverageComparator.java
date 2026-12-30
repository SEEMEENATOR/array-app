package com.example.arrayapp.repository.comparator;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;

import java.util.Comparator;
import java.util.OptionalDouble;

public class ArrayAverageComparator implements Comparator<IntArray> {

    private final ArrayService arrayService;

    public ArrayAverageComparator(ArrayService arrayService) {
        this.arrayService = arrayService;
    }

    @Override
    public int compare(IntArray first, IntArray second) {
        OptionalDouble firstAverage = arrayService.average(first);
        OptionalDouble secondAverage = arrayService.average(second);

        return Double.compare(
                firstAverage.orElse(0.0),
                secondAverage.orElse(0.0)
        );
    }
}