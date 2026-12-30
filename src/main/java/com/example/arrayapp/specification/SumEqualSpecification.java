
package com.example.arrayapp.specification;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.ArrayService;

import java.util.OptionalInt;

public class SumEqualSpecification implements Specification {

    private final ArrayService service;
    private final int value;

    public SumEqualSpecification(ArrayService service, int value) {
        this.service = service;
        this.value = value;
    }

    @Override
    public boolean specify(IntArray array) {
        OptionalInt sum = service.sum(array);

        if (sum.isPresent()) {
            return sum.getAsInt() == value;
        } else {
            return false;
        }
    }
}
