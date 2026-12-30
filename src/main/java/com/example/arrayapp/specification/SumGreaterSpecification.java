package com.example.arrayapp.specification;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;

import java.util.OptionalInt;

public class SumGreaterSpecification implements Specification {

    private final ArrayService service;
    private final int value;

    public SumGreaterSpecification(ArrayService service, int value) {
        this.service = service;
        this.value = value;
    }

    @Override
    public boolean specify(IntArray array) {
        OptionalInt sumOptional = service.sum(array);

        if(sumOptional.isPresent()) {
            return sumOptional.getAsInt() > value;
        }
        else {
            return false;
        }
    }
}
