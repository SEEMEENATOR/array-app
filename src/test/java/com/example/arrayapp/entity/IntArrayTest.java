package com.example.arrayapp.entity;

import com.example.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntArrayTest {

    private static final String ARRAY_ID = "test-array";
    private static final int[] ARRAY_VALUES = {10, 20, 30};
    private static final int INVALID_NEGATIVE_INDEX = -1;
    private static final int INVALID_UPPER_INDEX = 3;
    private static final int VALUE_TO_SET = 50;
    private static final String NEGATIVE_INDEX_ERROR =
            "Array index is out of bounds: -1";
    private static final String UPPER_INDEX_ERROR =
            "Array index is out of bounds: 3";

    @Test
    void shouldStoreArrayId() {
        IntArray array = new IntArray(ARRAY_ID, ARRAY_VALUES);

        assertEquals(ARRAY_ID, array.getId());
    }

    @Test
    void shouldThrowExceptionForNegativeIndex() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_VALUES);

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.getElement(INVALID_NEGATIVE_INDEX)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(NEGATIVE_INDEX_ERROR, actual);
    }

    @Test
    void shouldThrowExceptionForIndexOutOfBounds() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_VALUES);

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.getElement(INVALID_UPPER_INDEX)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(UPPER_INDEX_ERROR, actual);
    }

    @Test
    void shouldThrowExceptionWhenSettingInvalidIndex() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_VALUES);

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.setElement(INVALID_NEGATIVE_INDEX, VALUE_TO_SET)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(NEGATIVE_INDEX_ERROR, actual);
    }

    @Test
    void shouldThrowExceptionWhenSettingIndexOutOfBounds() {
        // Given
        IntArray array = new IntArray(ARRAY_ID, ARRAY_VALUES);

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.setElement(INVALID_UPPER_INDEX, VALUE_TO_SET)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(UPPER_INDEX_ERROR, actual);
    }
}
