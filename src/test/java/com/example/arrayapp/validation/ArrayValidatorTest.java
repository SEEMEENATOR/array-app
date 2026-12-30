
package com.example.arrayapp.validation;

import com.example.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayValidatorTest {

    private static final String NULL_LINE = null;
    private static final String INVALID_DATA_ERROR = "Invalid array data";
    private static final String EMPTY_LINE = "";
    private static final String BLANK_LINE = "   ";
    private static final String VALID_LINE = "10, 20, 30";
    private static final String INVALID_CHARACTERS_LINE = "10, abc, 30";
    private static final String INVALID_SEPARATORS_LINE = "11- 2 – 42-";
    private static final String NEGATIVE_NUMBERS_LINE = "-5, 10, -3";
    private static final String TRAILING_SEPARATOR_LINE = "10, 20, 30-";
    private static final String INTEGER_BOUNDARIES_LINE =
            "2147483647, -2147483648";

    @Test
    void shouldRejectNullLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(NULL_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldRejectEmptyLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(EMPTY_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldRejectBlankLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(BLANK_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldAcceptValidLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();
        assertDoesNotThrow(() -> validator.validate(VALID_LINE));
    }

    @Test
    void shouldRejectInvalidCharacters() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(INVALID_CHARACTERS_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldRejectInvalidSeparators() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(INVALID_SEPARATORS_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldAcceptNegativeNumbers() {
        // Given
        ArrayValidator validator = new ArrayValidator();
        assertDoesNotThrow(() -> validator.validate(NEGATIVE_NUMBERS_LINE));
    }

    @Test
    void shouldRejectTrailingSeparator() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(TRAILING_SEPARATOR_LINE)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(INVALID_DATA_ERROR, actual);
    }

    @Test
    void shouldAcceptIntegerBoundaries() {
        // Given
        ArrayValidator validator = new ArrayValidator();
        assertDoesNotThrow(() -> validator.validate(INTEGER_BOUNDARIES_LINE));
    }
}
