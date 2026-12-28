
package com.example.arrayapp.parser;

import com.example.arrayapp.exception.ArrayException;
import com.example.arrayapp.validation.ArrayValidator;

public class ArrayParserImpl implements ArrayParser {

    private static final String SEPARATOR_REGEX = "[,;\\s]+";
    private static final String DASH_REGEX = "\\s*[–]\\s*|\\s+-\\s+";

    private final ArrayValidator validator;

    public ArrayParserImpl(ArrayValidator validator) {
        this.validator = validator;
    }

    @Override
    public int[] parse(String line) throws ArrayException {
        validator.validate(line);

        String normalizedLine = line.strip()
                .replaceAll(DASH_REGEX, " ");

        String[] values = normalizedLine.split(SEPARATOR_REGEX);

        int[] result = new int[values.length];

        for (int i = 0; i < values.length; i++) {
            result[i] = Integer.parseInt(values[i]);
        }

        return result;
    }
}
