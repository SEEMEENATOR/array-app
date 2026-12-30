package com.example.arrayapp.specification;

import com.example.arrayapp.entity.IntArray;

public class FindByIdSpecificationImpl implements Specification {

    private final String id;

    public FindByIdSpecificationImpl(String id) {
        this.id = id;
    }

    @Override
    public boolean specify(IntArray array) {
        return array.getId().equals(id);
    }
}