package com.example.arrayapp.repository.comparator;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;

import java.util.Comparator;
import java.util.OptionalInt;

public class ArraySumComparator implements Comparator<IntArray> {

    private final ArrayService arrayService;

    public ArraySumComparator(ArrayService arrayService) {
        this.arrayService = arrayService;
    }

    @Override
    public int compare(IntArray first, IntArray second) {
        OptionalInt firstSum = arrayService.sum(first);
        OptionalInt secondSum = arrayService.sum(second);

        return Integer.compare(
                firstSum.orElse(0),
                secondSum.orElse(0)
        );
    }
}