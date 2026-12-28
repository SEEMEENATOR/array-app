package com.example.arrayapp.parser;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayParserImplTest {

    private ArrayParser parser;

    @BeforeEach
    void setUp() {
        ArrayValidator validator = new ArrayValidator();
        parser = new ArrayParserImpl(validator);
    }

    @Test
    void shouldParseCommaSeparatedNumbers() throws ArrayException {
        // Given
        String line = "10, 20, 30";

        // When
        int[] actual = parser.parse(line);

        // Then
        assertArrayEquals(new int[]{10, 20, 30}, actual);
    }

    @Test
    void shouldRejectInvalidData() {
        // Given
        String line = "10, abc, 30";

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(line)
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldRejectEmptyInput() {
        // Given
        String line = "";

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(line)
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldParseNumbersSeparatedBySpaces() throws ArrayException {
        // Given
        String line = "10 20 30";

        // When
        int[] actual = parser.parse(line);

        // Then
        assertArrayEquals(new int[]{10, 20, 30}, actual);
    }

    @Test
    void shouldParseNumbersSeparatedByDashes() throws ArrayException {
        // Given
        String line = "10 - 20 - 30";

        // When
        int[] actual = parser.parse(line);

        // Then
        assertArrayEquals(new int[]{10, 20, 30}, actual);
    }

    @Test
    void shouldRejectNullLine() {
        // Given
        String line = null;

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(line)
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldParseNegativeNumbers() throws ArrayException {
        // Given
        String line = "-5, 10, -3";

        // When
        int[] actual = parser.parse(line);

        // Then
        assertArrayEquals(new int[]{-5, 10, -3}, actual);
    }

    @Test
    void shouldParseEnDashSeparatedNumbers() throws ArrayException {
        // Given
        String line = "1 – 2 - 3";

        // When
        int[] actual = parser.parse(line);

        // Then
        assertArrayEquals(new int[]{1, 2, 3}, actual);
    }
}