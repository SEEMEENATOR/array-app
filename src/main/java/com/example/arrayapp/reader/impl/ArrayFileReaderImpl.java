package com.example.arrayapp.reader.impl;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.reader.ArrayFileReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ArrayFileReaderImpl implements ArrayFileReader {

    @Override
    public List<String> readArrayLines(String filePath) throws ArrayException {
        Path path = Paths.get(filePath);

        try {
            List<String> lines = Files.readAllLines(path);

            return lines;
        } catch (IOException e) {
            throw new ArrayException(
                    String.format("Error reading file: %s", filePath), e);
        }
    }
}