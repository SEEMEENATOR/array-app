package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayServiceImplTest {

    private ArrayService service;

    @BeforeEach
    void setUp() {
        service = new ArrayServiceImpl(
                new BubbleSortService(),
                new SelectionSortService(),
                new QuickSortService()
        );
    }

    @Test
    void findMinReturnsMinimumValue() {
        // Given
        IntArray array = new IntArray(new int[]{9, -3, 4, 0});

        // When
        Optional<Integer> result = service.findMin(array);

        // Then
        assertEquals(-3, result.orElseThrow());
    }

    @Test
    void findMinReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        Optional<Integer> result = service.findMin(array);

        // Then
        assertTrue(result.isEmpty());
    }

    @Test
    void findMaxReturnsMaximumValue() {
        // Given
        IntArray array = new IntArray(new int[]{9, -3, 4, 0});

        // When
        Optional<Integer> result = service.findMax(array);

        // Then
        assertEquals(9, result.orElseThrow());
    }

    @Test
    void findMaxReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        Optional<Integer> result = service.findMax(array);

        // Then
        assertTrue(result.isEmpty());
    }

    @Test
    void sumReturnsTotalOfAllElements() {
        // Given
        IntArray array = new IntArray(new int[]{1, 2, 3, -2});

        // When
        Optional<Integer> result = service.sum(array);

        // Then
        assertEquals(4, result.orElseThrow());
    }

    @Test
    void sumReturnsZeroForEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        Optional<Integer> result = service.sum(array);

        // Then
        assertEquals(0, result.orElseThrow());
    }

    @Test
    void averageReturnsArithmeticMean() {
        // Given
        IntArray array = new IntArray(new int[]{1, 2, 6});

        // When
        Optional<Double> result = service.average(array);

        // Then
        assertEquals(3.0, result.orElseThrow());
    }

    @Test
    void averageReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        Optional<Double> result = service.average(array);

        // Then
        assertTrue(result.isEmpty());
    }

    @Test
    void sortBubbleSortsArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4, 2, 8});

        // When
        int[] result = service.sortBubble(array);

        // Then
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, result);
    }

    @Test
    void sortSelectionSortsArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4, 2, 8});

        // When
        int[] result = service.sortSelection(array);

        // Then
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, result);
    }

    @Test
    void sortQuickSortsArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4, 2, 8});

        // When
        int[] result = service.sortQuick(array);

        // Then
        assertArrayEquals(new int[]{1, 2, 4, 5, 8}, result);
    }

    @Test
    void bubbleSortDoesNotModifyOriginalArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4});

        // When
        service.sortBubble(array);

        // Then
        assertArrayEquals(new int[]{5, 1, 4}, array.toArray());
    }

    @Test
    void selectionSortDoesNotModifyOriginalArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4});

        // When
        service.sortSelection(array);

        // Then
        assertArrayEquals(new int[]{5, 1, 4}, array.toArray());
    }

    @Test
    void quickSortDoesNotModifyOriginalArray() {
        // Given
        IntArray array = new IntArray(new int[]{5, 1, 4});

        // When
        service.sortQuick(array);

        // Then
        assertArrayEquals(new int[]{5, 1, 4}, array.toArray());
    }

    @Test
    void bubbleSortHandlesEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        int[] result = service.sortBubble(array);

        // Then
        assertArrayEquals(new int[]{}, result);
    }

    @Test
    void selectionSortHandlesEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        int[] result = service.sortSelection(array);

        // Then
        assertArrayEquals(new int[]{}, result);
    }

    @Test
    void quickSortHandlesEmptyArray() {
        // Given
        IntArray array = new IntArray(new int[]{});

        // When
        int[] result = service.sortQuick(array);

        // Then
        assertArrayEquals(new int[]{}, result);
    }
}