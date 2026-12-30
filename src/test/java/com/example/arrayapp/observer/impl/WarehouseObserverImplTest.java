package com.example.arrayapp.observer.impl;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.repository.ArrayRepository;
import com.example.arrayapp.repository.impl.ArrayRepositoryImpl;
import com.example.arrayapp.warehouse.ArrayStatistics;
import com.example.arrayapp.warehouse.Warehouse;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class WarehouseObserverImplTest {

    private ArrayRepository repository;
    private Warehouse warehouse;
    private IntArray array;

    @BeforeEach
    void setUp() {
        repository = ArrayRepositoryImpl.getInstance();
        warehouse = Warehouse.getInstance();

        array = new IntArray("test-array", new int[]{2, 4, 6});
        repository.add(array);
    }

    @AfterEach
    void tearDown() {
        repository.remove(array);
    }

    @Test
    void shouldUpdateStatisticsWhenArrayElementChanges() throws ArrayException {
        Optional<ArrayStatistics> initialStatistics =
                warehouse.getStatistics(array.getId());

        assertTrue(initialStatistics.isPresent());

        assertAll(
                () -> assertEquals(12, initialStatistics.get().getSum()),
                () -> assertEquals(4.0, initialStatistics.get().getAverage()),
                () -> assertEquals(2, initialStatistics.get().getMin()),
                () -> assertEquals(6, initialStatistics.get().getMax())
        );

        array.setElement(0, 10);

        Optional<ArrayStatistics> updatedStatistics =
                warehouse.getStatistics(array.getId());

        assertTrue(updatedStatistics.isPresent());

        assertAll(
                () -> assertEquals(20, updatedStatistics.get().getSum()),
                () -> assertEquals(20.0 / 3, updatedStatistics.get().getAverage()),
                () -> assertEquals(4, updatedStatistics.get().getMin()),
                () -> assertEquals(10, updatedStatistics.get().getMax())
        );
    }
}