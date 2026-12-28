
package com.example.arrayapp.validation;

import com.example.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ArrayValidatorTest {

    @Test
    void shouldRejectNullLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(null)
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldRejectEmptyLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate("")
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldRejectBlankLine() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate("   ")
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldAcceptValidLine() throws ArrayException {
        // Given
        ArrayValidator validator = new ArrayValidator();
        String line = "10, 20, 30";

        // When
        boolean actual = validateSuccessfully(validator, line);

        // Then
        assertTrue(actual);
    }

    @Test
    void shouldRejectInvalidCharacters() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate("10, abc, 30")
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldRejectInvalidSeparators() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate("11- 2 – 42-")
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldAcceptNegativeNumbers() throws ArrayException {
        // Given
        ArrayValidator validator = new ArrayValidator();
        String line = "-5, 10, -3";

        // When
        boolean actual = validateSuccessfully(validator, line);

        // Then
        assertTrue(actual);
    }

    @Test
    void shouldRejectTrailingSeparator() {
        // Given
        ArrayValidator validator = new ArrayValidator();

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate("10, 20, 30-")
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    @Test
    void shouldAcceptIntegerBoundaries() throws ArrayException {
        // Given
        ArrayValidator validator = new ArrayValidator();
        String line = "2147483647, -2147483648";

        // When
        boolean actual = validateSuccessfully(validator, line);

        // Then
        assertTrue(actual);
    }

    @Test
    void shouldRejectIntegerOutsideRange() {
        // Given
        ArrayValidator validator = new ArrayValidator();
        String line = "2147483648";

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> validator.validate(line)
        );

        // Then
        assertEquals("Invalid array data", exception.getMessage());
    }

    private boolean validateSuccessfully(
            ArrayValidator validator,
            String line
    ) throws ArrayException {
        validator.validate(line);
        return true;
    }
}
