package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;
import java.util.Optional;

public interface ArrayService {

    Optional<Integer> findMin(IntArray array);

    Optional<Integer> findMax(IntArray array);

    Optional<Integer> sum(IntArray array);

    Optional<Double> average(IntArray array);

    int[] sortBubble(IntArray array);

    int[] sortSelection(IntArray array);

    int[] sortQuick(IntArray array);
}