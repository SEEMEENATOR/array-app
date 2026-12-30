package com.example.arrayapp.service;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.service.impl.ArrayServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.OptionalDouble;
import java.util.OptionalInt;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayServiceImplTest {

    private static final String ARRAY_ID = "test-array";
    private static final int[] ARRAY_WITH_NEGATIVE_VALUES = {9, -3, 4, 0};
    private static final int[] ARRAY_FOR_SUM = {1, 2, 3, -2};
    private static final int[] ARRAY_FOR_AVERAGE = {1, 2, 6};
    private static final int[] EMPTY_ARRAY = {};
    private static final OptionalInt MINIMUM = OptionalInt.of(-3);
    private static final OptionalInt MAXIMUM = OptionalInt.of(9);
    private static final OptionalInt SUM = OptionalInt.of(4);
    private static final OptionalInt ZERO = OptionalInt.of(0);
    private static final OptionalDouble AVERAGE = OptionalDouble.of(3.0);
    private static final OptionalInt EMPTY_INT_RESULT = OptionalInt.empty();
    private static final OptionalDouble EMPTY_DOUBLE_RESULT = OptionalDouble.empty();

    private ArrayService service;

    @BeforeEach
    void setUp() {
        service = new ArrayServiceImpl();
    }

    @Test
    void findMinReturnsMinimumValue() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_WITH_NEGATIVE_VALUES);

        // When
        OptionalInt actual = service.findMin(array);

        // Then
        assertEquals(MINIMUM, actual);
    }

    @Test
    void findMinReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, EMPTY_ARRAY);

        // When
        OptionalInt actual = service.findMin(array);

        // Then
        assertEquals(EMPTY_INT_RESULT, actual);
    }

    @Test
    void findMaxReturnsMaximumValue() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_WITH_NEGATIVE_VALUES);

        // When
        OptionalInt actual = service.findMax(array);

        // Then
        assertEquals(MAXIMUM, actual);
    }

    @Test
    void findMaxReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, EMPTY_ARRAY);

        // When
        OptionalInt actual = service.findMax(array);

        // Then
        assertEquals(EMPTY_INT_RESULT, actual);
    }

    @Test
    void sumReturnsTotalOfAllElements() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_FOR_SUM);

        // When
        OptionalInt actual = service.sum(array);

        // Then
        assertEquals(SUM, actual);
    }

    @Test
    void sumReturnsZeroForEmptyArray() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, EMPTY_ARRAY);

        // When
        OptionalInt actual = service.sum(array);

        // Then
        assertEquals(ZERO, actual);
    }

    @Test
    void averageReturnsArithmeticMean() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_FOR_AVERAGE);

        // When
        OptionalDouble actual = service.average(array);

        // Then
        assertEquals(AVERAGE, actual);
    }

    @Test
    void averageReturnsEmptyOptionalForEmptyArray() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, EMPTY_ARRAY);

        // When
        OptionalDouble actual = service.average(array);

        // Then
        assertEquals(EMPTY_DOUBLE_RESULT, actual);
    }
}