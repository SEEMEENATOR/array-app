package com.example.arrayapp.factory;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.factory.impl.IntArrayFactoryImpl;
import com.example.arrayapp.parser.ArrayParser;
import com.example.arrayapp.parser.impl.ArrayParserImpl;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

class IntArrayFactoryImplTest {

    private static final List<String> VALID_LINES = List.of(
            "10, 20, 30",
            "4 5 6",
            "7, 8, 9"
    );
    private static final List<String> LINES_WITH_INVALID_ENTRY = List.of(
            "10, 20, 30",
            "4, abc, 6",
            "7, 8, 9"
    );
    private static final int[][] EXPECTED_ARRAYS = {
            {10, 20, 30},
            {4, 5, 6},
            {7, 8, 9}
    };
    private static final int[][] EXPECTED_ARRAYS_WITH_INVALID_ENTRY = {
            {10, 20, 30},
            {7, 8, 9}
    };

    private IntArrayFactory factory;

    @BeforeEach
    void setUp() {
        ArrayParser parser = new ArrayParserImpl(new ArrayValidator());
        factory = new IntArrayFactoryImpl(parser);
    }

    @Test
    void shouldCreateArraysFromValidInput() {
        // Given
        // When
        List<IntArray> arrays = factory.createArrays(VALID_LINES);
        int[][] actual = arrays.stream()
                .map(IntArray::toArray)
                .toArray(int[][]::new);

        // Then
        assertArrayEquals(EXPECTED_ARRAYS, actual);
    }

    @Test
    void shouldCreateArraysWithUniqueIds() {
        List<IntArray> arrays = factory.createArrays(VALID_LINES);

        assertEquals(3, arrays.size());
        assertNotEquals(arrays.get(0).getId(), arrays.get(1).getId());
        assertNotEquals(arrays.get(1).getId(), arrays.get(2).getId());
        assertNotEquals(arrays.get(0).getId(), arrays.get(2).getId());
    }

    @Test
    void shouldSkipInvalidLinesAndCreateValidArrays() {
        // Given
        // When
        List<IntArray> arrays = factory.createArrays(LINES_WITH_INVALID_ENTRY);
        int[][] actual = arrays.stream()
                .map(IntArray::toArray)
                .toArray(int[][]::new);

        // Then
        assertArrayEquals(EXPECTED_ARRAYS_WITH_INVALID_ENTRY, actual);
    }
}