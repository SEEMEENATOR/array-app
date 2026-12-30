package com.example.arrayapp.factory.impl;

import com.example.arrayapp.entity.IntArray;
import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.factory.IntArrayFactory;
import com.example.arrayapp.parser.ArrayParser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class IntArrayFactoryImpl implements IntArrayFactory {

    private static final Logger logger =
            LogManager.getLogger(IntArrayFactoryImpl.class);

    private final ArrayParser parser;

    public IntArrayFactoryImpl(ArrayParser parser) {
        this.parser = parser;
    }

    @Override
    public List<IntArray> createArrays(List<String> lines) {
        List<IntArray> arrays = new ArrayList<>();

        for (String line : lines) {
            try {
                int[] values = parser.parse(line);
                IntArray array = new IntArray(
                        UUID.randomUUID().toString(),
                        values
                );
                arrays.add(array);
            } catch (ArrayException e) {
                logger.warn("Invalid array line skipped: {}", line);
            }
        }

        logger.info("Successfully created {} arrays", arrays.size());

        return arrays;
    }
}