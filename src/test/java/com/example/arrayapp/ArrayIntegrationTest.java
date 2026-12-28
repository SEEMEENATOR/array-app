
package com.example.arrayapp;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.factory.IntArrayFactory;
import com.example.arrayapp.factory.IntArrayFactoryImpl;
import com.example.arrayapp.parser.ArrayParser;
import com.example.arrayapp.parser.ArrayParserImpl;
import com.example.arrayapp.reader.ArrayFileReader;
import com.example.arrayapp.reader.ArrayFileReaderImpl;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayIntegrationTest {

    private static final List<IntArray> EXPECTED_ARRAYS = List.of(
            new IntArray(new int[]{10, 20, 30}),
            new IntArray(new int[]{4, 5, 6}),
            new IntArray(new int[]{7, 8, 9}),
            new IntArray(new int[]{15, 25, 35})
    );

    private ArrayFileReader reader;
    private IntArrayFactory factory;

    @BeforeEach
    void setUp() {
        reader = new ArrayFileReaderImpl();

        ArrayValidator validator = new ArrayValidator();
        ArrayParser parser = new ArrayParserImpl(validator);

        factory = new IntArrayFactoryImpl(parser);
    }

    @Test
    void shouldReadFileAndCreateOnlyValidArrays() throws ArrayException {
        // Given
        String filePath = "data/arrays.txt";

        // When
        List<IntArray> actualArrays = readAndCreateArrays(filePath);

        // Then
        assertEquals(EXPECTED_ARRAYS.size(), actualArrays.size());
        assertArrayEquals(
                EXPECTED_ARRAYS.get(0).toArray(),
                actualArrays.get(0).toArray()
        );
        assertArrayEquals(
                EXPECTED_ARRAYS.get(1).toArray(),
                actualArrays.get(1).toArray()
        );
        assertArrayEquals(
                EXPECTED_ARRAYS.get(2).toArray(),
                actualArrays.get(2).toArray()
        );
        assertArrayEquals(
                EXPECTED_ARRAYS.get(3).toArray(),
                actualArrays.get(3).toArray()
        );
    }

    private List<IntArray> readAndCreateArrays(String filePath)
            throws ArrayException {
        List<String> lines = reader.readArrayLines(filePath);
        List<IntArray> arrays = factory.createArrays(lines);

        return arrays;
    }
}
