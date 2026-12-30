package com.example.arrayapp.specification;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;
import com.example.arrayapp.specification.Specification;

import java.util.OptionalDouble;

public class FindByAverageGreaterThanSpecificationImpl implements Specification {

    private final ArrayService arrayService;
    private final double value;

    public FindByAverageGreaterThanSpecificationImpl(
            ArrayService arrayService, double value) {
        this.arrayService = arrayService;
        this.value = value;
    }

    @Override
    public boolean specify(IntArray array) {
        OptionalDouble average = arrayService.average(array);

        return average.isPresent() && average.getAsDouble() > value;
    }
}