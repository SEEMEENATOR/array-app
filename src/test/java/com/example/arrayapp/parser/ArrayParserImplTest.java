package com.example.arrayapp.parser;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.parser.impl.ArrayParserImpl;
import com.example.arrayapp.validation.ArrayValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayParserImplTest {

    private static final String COMMA_SEPARATED_LINE = "10, 20, 30";
    private static final String INVALID_LINE = "10, abc, 30";
    private static final String EMPTY_LINE = "";
    private static final String SPACE_SEPARATED_LINE = "10 20 30";
    private static final String DASH_SEPARATED_LINE = "10 - 20 - 30";
    private static final String NEGATIVE_NUMBERS_LINE = "-5, 10, -3";
    private static final String EN_DASH_SEPARATED_LINE = "1 – 2 - 3";
    private static final String NULL_LINE = null;
    private static final String INVALID_DATA_ERROR = "Invalid array data";
    private static final int[] THREE_TEN_TWENTY_THIRTY = {10, 20, 30};
    private static final int[] NEGATIVE_FIVE_TEN_NEGATIVE_THREE = {-5, 10, -3};
    private static final int[] ONE_TWO_THREE = {1, 2, 3};

    private ArrayParser parser;

    @BeforeEach
    void setUp() {
        ArrayValidator validator = new ArrayValidator();
        parser = new ArrayParserImpl(validator);
    }

    @Test
    void shouldParseCommaSeparatedNumbers() throws ArrayException {
        // Given
        // When
        int[] actual = parser.parse(COMMA_SEPARATED_LINE);

        // Then
        assertArrayEquals(THREE_TEN_TWENTY_THIRTY, actual);
    }

    @Test
    void shouldRejectInvalidData() {
        // Given
        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(INVALID_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldRejectEmptyInput() {
        // Given
        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(EMPTY_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldParseNumbersSeparatedBySpaces() throws ArrayException {
        // Given
        // When
        int[] actual = parser.parse(SPACE_SEPARATED_LINE);

        // Then
        assertArrayEquals(THREE_TEN_TWENTY_THIRTY, actual);
    }

    @Test
    void shouldParseNumbersSeparatedByDashes() throws ArrayException {
        // Given
        // When
        int[] actual = parser.parse(DASH_SEPARATED_LINE);

        // Then
        assertArrayEquals(THREE_TEN_TWENTY_THIRTY, actual);
    }

    @Test
    void shouldRejectNullLine() {
        // Given
        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> parser.parse(NULL_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldParseNegativeNumbers() throws ArrayException {
        // Given
        // When
        int[] actual = parser.parse(NEGATIVE_NUMBERS_LINE);

        // Then
        assertArrayEquals(NEGATIVE_FIVE_TEN_NEGATIVE_THREE, actual);
    }

    @Test
    void shouldParseEnDashSeparatedNumbers() throws ArrayException {
        // Given
        // When
        int[] actual = parser.parse(EN_DASH_SEPARATED_LINE);

        // Then
        assertArrayEquals(ONE_TWO_THREE, actual);
    }
}