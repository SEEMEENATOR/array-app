package com.example.arrayapp.reader;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.reader.impl.ArrayFileReaderImpl;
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

    private static final String INPUT_FILE_NAME = "arrays.txt";
    private static final String NON_EXISTING_FILE_PATH = "non-existing-file.txt";
    private static final List<String> FILE_LINES = List.of(
            "10, 20, 30",
            "4 5 6",
            "7-8-9"
    );
    private static final String NON_EXISTING_FILE_ERROR =
            "Error reading file: non-existing-file.txt";

    private ArrayFileReader reader;

    @BeforeEach
    void setUp() {
        reader = new ArrayFileReaderImpl();
    }

    @Test
    void readArrayLinesValidFile(@TempDir Path tempDir)
            throws IOException, ArrayException {
        // Given
        Path file = tempDir.resolve(INPUT_FILE_NAME);

        Files.write(file, FILE_LINES);

        // When
        List<String> actual = reader.readArrayLines(file.toString());

        // Then
        assertEquals(FILE_LINES, actual);
    }

    @Test
    void readArrayLinesNonExistingFile() {
        // Given
        // When
        ArrayException exception = assertThrows(
                ArrayException.class,
                () -> reader.readArrayLines(NON_EXISTING_FILE_PATH)
        );
        String actual = exception.getMessage();

        // Then
        assertEquals(NON_EXISTING_FILE_ERROR, actual);
    }
}