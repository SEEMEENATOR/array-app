package com.example.arrayapp.repository;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.specification.Specification;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public interface ArrayRepository {

    boolean add(IntArray array);

    boolean remove(IntArray array);

    Optional<IntArray> findById(String id);

    List<IntArray> getAll();

    List<IntArray> query(Specification specification);

    List<IntArray> sort(Comparator<IntArray> comparator);
}
