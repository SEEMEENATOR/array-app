
package com.example.arrayapp.validation;

import com.example.arrayapp.exception.ArrayException;

public class ArrayValidator {

    private static final String INTEGER_REGEX = "[+-]?\\d+";
    private static final String SEPARATOR_REGEX = "[,;\\s]+";
    private static final String DASH_REGEX = "\\s*[–]\\s*|\\s+-\\s+";
    private static final String TRAILING_DASH_REGEX = ".*[-–]\\s*$";
    private static final String MAX_INT_VALUE = "2147483647";
    private static final String MIN_INT_ABSOLUTE_VALUE = "2147483648";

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
                if (!value.matches(INTEGER_REGEX)
                        || !isWithinIntRange(value)) {
                    valid = false;
                    break;
                }
            }
        }

        return valid;
    }

    private boolean isWithinIntRange(String value) {
        boolean negative = value.startsWith("-");
        String digits = value;

        if (value.startsWith("-") || value.startsWith("+")) {
            digits = value.substring(1);
        }

        int firstNonZero = 0;

        while (firstNonZero < digits.length() - 1
                && digits.charAt(firstNonZero) == '0') {
            firstNonZero++;
        }

        digits = digits.substring(firstNonZero);

        String limit = negative
                ? MIN_INT_ABSOLUTE_VALUE
                : MAX_INT_VALUE;

        boolean withinRange = digits.length() < limit.length();

        if (digits.length() == limit.length()) {
            withinRange = digits.compareTo(limit) <= 0;
        }

        return withinRange;
    }
}
