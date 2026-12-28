package com.example.arrayapp.entity;

import com.example.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class IntArrayTest {

    @Test
    void shouldThrowExceptionForNegativeIndex() {
        // Given
        IntArray array = new IntArray(new int[]{10, 20, 30});

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.getElement(-1)
        );

        // Then
        assertEquals(
                "Array index is out of bounds: -1",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionForIndexOutOfBounds() {
        // Given
        IntArray array = new IntArray(new int[]{10, 20, 30});

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.getElement(3)
        );

        // Then
        assertEquals(
                "Array index is out of bounds: 3",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionWhenSettingInvalidIndex() {
        // Given
        IntArray array = new IntArray(new int[]{10, 20, 30});

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.setElement(-1, 50)
        );

        // Then
        assertEquals(
                "Array index is out of bounds: -1",
                exception.getMessage()
        );
    }

    @Test
    void shouldThrowExceptionWhenSettingIndexOutOfBounds() {
        // Given
        IntArray array = new IntArray(new int[]{10, 20, 30});

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> array.setElement(3, 50)
        );

        // Then
        assertEquals(
                "Array index is out of bounds: 3",
                exception.getMessage()
        );
    }
}
