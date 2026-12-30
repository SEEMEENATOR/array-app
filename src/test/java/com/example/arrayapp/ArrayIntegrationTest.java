
package com.example.arrayapp;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.factory.IntArrayFactory;
import com.example.arrayapp.factory.impl.IntArrayFactoryImpl;
import com.example.arrayapp.parser.ArrayParser;
import com.example.arrayapp.parser.impl.ArrayParserImpl;
import com.example.arrayapp.reader.ArrayFileReader;
import com.example.arrayapp.reader.impl.ArrayFileReaderImpl;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

class ArrayIntegrationTest {

    private static final String INPUT_FILE_PATH = "data/arrays.txt";
    private static final int[][] EXPECTED_ARRAYS = {
            {10, 20, 30},
            {4, 5, 6},
            {7, 8, 9},
            {15, 25, 35}
    };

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
        // When
        List<IntArray> actualArrays = readAndCreateArrays(INPUT_FILE_PATH);
        int[][] actual = actualArrays.stream()
                .map(IntArray::toArray)
                .toArray(int[][]::new);

        // Then
        assertArrayEquals(EXPECTED_ARRAYS, actual);
    }

    private List<IntArray> readAndCreateArrays(String filePath)
            throws ArrayException {
        List<String> lines = reader.readArrayLines(filePath);
        List<IntArray> arrays = factory.createArrays(lines);

        return arrays;
    }
}
