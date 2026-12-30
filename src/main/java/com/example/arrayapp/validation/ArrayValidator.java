package com.example.arrayapp.validation;

import com.example.arrayapp.exception.ArrayException;

public class ArrayValidator {

    private static final String INTEGER_REGEX = "[+-]?\\d+";
    public static final String SEPARATOR_REGEX = "[,;\\s]+";
    public static final String DASH_REGEX = "\\s*[–]\\s*|\\s+-\\s+";
    private static final String TRAILING_DASH_REGEX = ".*[-–]\\s*$";

    public void validate(String line) throws ArrayException {
        if (line == null || !isValid(line.strip())) {
            throw new ArrayException("Invalid array data");
        }
    }

    private boolean isValid(String line) {
        boolean valid = !line.isBlank();

        if (valid) {
            valid = !line.matches(TRAILING_DASH_REGEX);
        }

        if (valid) {
            String normalizedLine = line.replaceAll(DASH_REGEX, " ");
            String[] values = normalizedLine.split(SEPARATOR_REGEX);

            for (String value : values) {
                if (!value.matches(INTEGER_REGEX)) {
                    valid = false;
                    break;
                }
            }
        }

        return valid;
    }
}