package com.example.arrayapp.reader;

import com.example.arrayapp.exception.ArrayException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ArrayFileReaderImplTest {

    private ArrayFileReader reader;

    @BeforeEach
    void setUp() {
        reader = new ArrayFileReaderImpl();
    }

    @Test
    void readArrayLinesValidFile(@TempDir Path tempDir)
            throws IOException, ArrayException {
        // Given
        Path file = tempDir.resolve("arrays.txt");

        List<String> expected = List.of(
                "10, 20, 30",
                "4 5 6",
                "7-8-9"
        );

        Files.write(file, expected);

        // When
        List<String> actual = reader.readArrayLines(file.toString());

        // Then
        assertEquals(expected, actual);
    }

    @Test
    void readArrayLinesNonExistingFile() {
        // Given
        String filePath = "non-existing-file.txt";

        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> reader.readArrayLines(filePath)
        );

        // Then
        assertEquals(
                "Error reading file: " + filePath,
                exception.getMessage()
        );
    }
}