package com.example.arrayapp.factory;
import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.parser.ArrayParser;
import com.example.arrayapp.parser.ArrayParserImpl;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class IntArrayFactoryImplTest {

    private IntArrayFactory factory;

    @BeforeEach
    void setUp() {
        ArrayParser parser = new ArrayParserImpl(new ArrayValidator());
        factory = new IntArrayFactoryImpl(parser);
    }

    @Test
    void shouldCreateArraysFromValidInput() {
        // Given
        List<String> lines = List.of(
                "10, 20, 30",
                "4 5 6",
                "7, 8, 9"
        );

        // When
        List<IntArray> result = factory.createArrays(lines);

        // Then
        assertEquals(3, result.size());
        assertArrayEquals(new int[]{10, 20, 30}, result.get(0).toArray());
        assertArrayEquals(new int[]{4, 5, 6}, result.get(1).toArray());
        assertArrayEquals(new int[]{7, 8, 9}, result.get(2).toArray());
    }
    @Test
    void shouldSkipInvalidLinesAndCreateValidArrays() {
        // Given
        List<String> lines = List.of(
                "10, 20, 30",
                "4, abc, 6",
                "7, 8, 9"
        );

        // When
        List<IntArray> arrays = factory.createArrays(lines);

        // Then
        assertEquals(2, arrays.size());
        assertArrayEquals(new int[]{10, 20, 30}, arrays.get(0).toArray());
        assertArrayEquals(new int[]{7, 8, 9}, arrays.get(1).toArray());
    }
}