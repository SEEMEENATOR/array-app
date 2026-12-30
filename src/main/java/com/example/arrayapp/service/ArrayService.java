package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;
import java.util.OptionalDouble;
import java.util.OptionalInt;

public interface ArrayService {

    OptionalInt findMin(IntArray array);

    OptionalInt findMax(IntArray array);

    OptionalInt sum(IntArray array);

    OptionalDouble average(IntArray array);
}