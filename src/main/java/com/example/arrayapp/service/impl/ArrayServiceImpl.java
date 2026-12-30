package com.example.arrayapp.service.impl;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;

import java.util.OptionalDouble;
import java.util.OptionalInt;

public class ArrayServiceImpl implements ArrayService {

    @Override
    public OptionalInt findMin(IntArray array) {
        int[] values = array.toArray();

        if (values.length > 0) {
            int min = values[0];

            for (int element : values) {
                if (element < min) {
                    min = element;
                }
            }

            return OptionalInt.of(min);
        } else {
            return OptionalInt.empty();
        }
    }

    @Override
    public OptionalInt findMax(IntArray array) {
        int[] values = array.toArray();

        if (values.length > 0) {
            int max = values[0];

            for (int element : values) {
                if (element > max) {
                    max = element;
                }
            }

            return OptionalInt.of(max);
        } else {
            return OptionalInt.empty();
        }
    }

    @Override
    public OptionalInt sum(IntArray array) {
        int sum = 0;

        for (int value : array.toArray()) {
            sum += value;
        }

        return OptionalInt.of(sum);
    }

    @Override
    public OptionalDouble average(IntArray array) {
        int length = array.getLength();

        if (length > 0) {
            return OptionalDouble.of((double) sum(array).getAsInt() / length);
        } else {
            return OptionalDouble.empty();
        }
    }
}