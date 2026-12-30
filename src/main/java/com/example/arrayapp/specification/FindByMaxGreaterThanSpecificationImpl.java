package com.example.arrayapp.specification;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;
import com.example.arrayapp.specification.Specification;

import java.util.OptionalInt;

public class FindByMaxGreaterThanSpecificationImpl implements Specification {

    private final ArrayService arrayService;
    private final int value;

    public FindByMaxGreaterThanSpecificationImpl(
            ArrayService arrayService, int value) {
        this.arrayService = arrayService;
        this.value = value;
    }

    @Override
    public boolean specify(IntArray array) {
        OptionalInt max = arrayService.findMax(array);

        return max.isPresent() && max.getAsInt() > value;
    }
}