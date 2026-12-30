package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.factory.SortServiceFactory;
import com.example.arrayapp.factory.impl.SortServiceFactoryImpl;
import com.example.arrayapp.factory.SortType;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

class SortServiceTest {

    private static final String ARRAY_ID = "test-array";
    private static final int[] UNSORTED_VALUES = {5, -2, 4, 4, 0, -8};
    private static final int[] SORTED_VALUES = {-8, -2, 0, 4, 4, 5};
    private static final int[] EMPTY_VALUES = {};
    private static final int[] SINGLE_VALUE = {7};

    private final SortServiceFactory sortServiceFactory =
            new SortServiceFactoryImpl();
    private final List<SortService> sorters = List.of(
            sortServiceFactory.createSortService(SortType.BUBBLE),
            sortServiceFactory.createSortService(SortType.SELECTION)
    );

    @Test
    void factoryCreatesRequestedSortImplementation() {
        SortService bubbleSort = sortServiceFactory.createSortService(SortType.BUBBLE);
        SortService selectionSort = sortServiceFactory.createSortService(SortType.SELECTION);

        assertAll(
                () -> assertInstanceOf(BubbleSortService.class, bubbleSort),
                () -> assertInstanceOf(SelectionSortService.class, selectionSort)
        );
    }

    @Test
    void eachSortImplementationSortsWithoutModifyingTheOriginalArray() {
        List<Executable> assertions = new ArrayList<>();

        for (SortService sorter : sorters) {
            IntArray array = new IntArray(ARRAY_ID, UNSORTED_VALUES);
            int[] actualSorted = sorter.sort(array);
            int[] actualOriginal = array.toArray();

            assertions.add(() -> assertAll(
                    sorter.getClass().getSimpleName(),
                    () -> assertArrayEquals(SORTED_VALUES, actualSorted),
                    () -> assertArrayEquals(UNSORTED_VALUES, actualOriginal)
            ));
        }

        assertAll(assertions);
    }

    @Test
    void eachSortImplementationHandlesEmptyAndSingleElementArrays() {
        List<Executable> assertions = new ArrayList<>();

        for (SortService sorter : sorters) {
            int[] actualEmpty = sorter.sort(new IntArray(ARRAY_ID, EMPTY_VALUES));
            int[] actualSingleElement = sorter.sort(
                    new IntArray(ARRAY_ID, SINGLE_VALUE)
            );

            assertions.add(() -> assertAll(
                    sorter.getClass().getSimpleName(),
                    () -> assertArrayEquals(EMPTY_VALUES, actualEmpty),
                    () -> assertArrayEquals(SINGLE_VALUE, actualSingleElement)
            ));
        }

        assertAll(assertions);
    }
}
