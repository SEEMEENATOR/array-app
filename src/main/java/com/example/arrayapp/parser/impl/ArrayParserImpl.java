package com.example.arrayapp.parser.impl;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.parser.ArrayParser;
import com.example.arrayapp.validation.ArrayValidator;

public class ArrayParserImpl implements ArrayParser {

    private final ArrayValidator validator;

    public ArrayParserImpl(ArrayValidator validator) {
        this.validator = validator;
    }

    @Override
    public int[] parse(String line) throws ArrayException {
        validator.validate(line);

        String normalizedLine = line.strip()
                .replaceAll(ArrayValidator.DASH_REGEX, " ");

        String[] values = normalizedLine.split(ArrayValidator.SEPARATOR_REGEX);

        int[] result = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            result[i] = Integer.parseInt(values[i]);
        }

        return result;
    }
}