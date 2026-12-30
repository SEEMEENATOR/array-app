package com.example.arrayapp.repository.impl;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.repository.ArrayRepository;
import com.example.arrayapp.specification.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;

import com.example.arrayapp.observer.ArrayObserver;
import com.example.arrayapp.observer.impl.WarehouseObserverImpl;
import com.example.arrayapp.service.ArrayService;
import com.example.arrayapp.service.impl.ArrayServiceImpl;
import com.example.arrayapp.warehouse.Warehouse;

public class ArrayRepositoryImpl implements ArrayRepository {

    private static final ArrayRepositoryImpl INSTANCE =
            new ArrayRepositoryImpl();

    private final ArrayObserver observer;

    private final List<IntArray> arrays = new ArrayList<>();

    private ArrayRepositoryImpl() {
        ArrayService arrayService = new ArrayServiceImpl();
        observer = new WarehouseObserverImpl(arrayService);
    }

    public static ArrayRepositoryImpl getInstance() {
        return INSTANCE;
    }

    @Override
    public boolean add(IntArray array) {
        for (IntArray current : arrays) {
            if (current.getId().equals(array.getId())) {
                return false;
            }
        }

        arrays.add(array);
        array.addObserver(observer);
        observer.update(array);

        return true;
    }

    @Override
    public boolean remove(IntArray array) {
        for (int i = 0; i < arrays.size(); i++) {
            if (arrays.get(i).getId().equals(array.getId())) {
                IntArray removedArray = arrays.remove(i);

                removedArray.removeObserver(observer);
                Warehouse.getInstance().remove(removedArray.getId());

                return true;
            }
        }

        return false;
    }

    @Override
    public Optional<IntArray> findById(String id) {
        for (IntArray array : arrays) {
            if (array.getId().equals(id)) {
                return Optional.of(array);
            }
        }

        return Optional.empty();
    }

    @Override
    public List<IntArray> getAll() {
        return new ArrayList<>(arrays);
    }

    @Override
    public List<IntArray> query(Specification specification) {
        List<IntArray> result = new ArrayList<>();

        for (IntArray array : arrays) {
            if (specification.specify(array)) {
                result.add(array);
            }
        }

        return result;
    }

    @Override
    public List<IntArray> sort(Comparator<IntArray> comparator) {
        List<IntArray> sortedArrays = new ArrayList<>(arrays);
        sortedArrays.sort(comparator);
        return sortedArrays;
    }
}
