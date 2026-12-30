package com.example.arrayapp.observer.impl;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.observer.ArrayObserver;
import com.example.arrayapp.service.ArrayService;
import com.example.arrayapp.warehouse.ArrayStatistics;
import com.example.arrayapp.warehouse.Warehouse;

import java.util.OptionalDouble;
import java.util.OptionalInt;

public class WarehouseObserverImpl implements ArrayObserver {

    private final ArrayService arrayService;
    private final Warehouse warehouse;

    public WarehouseObserverImpl(ArrayService arrayService) {
        this.arrayService = arrayService;
        this.warehouse = Warehouse.getInstance();
    }

    @Override
    public void update(IntArray array) {
        OptionalInt sum = arrayService.sum(array);
        OptionalDouble average = arrayService.average(array);
        OptionalInt min = arrayService.findMin(array);
        OptionalInt max = arrayService.findMax(array);

        if (sum.isPresent()
                && average.isPresent()
                && min.isPresent()
                && max.isPresent()) {

            ArrayStatistics statistics = new ArrayStatistics(
                    sum.getAsInt(),
                    average.getAsDouble(),
                    min.getAsInt(),
                    max.getAsInt()
            );

            warehouse.put(array.getId(), statistics);
        } else {
            warehouse.remove(array.getId());
        }
    }
}