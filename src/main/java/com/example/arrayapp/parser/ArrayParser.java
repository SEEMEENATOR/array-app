package com.example.arrayapp.parser;

import com.example.arrayapp.exception.ArrayException;

public interface ArrayParser {

    int[] parse(String line) throws ArrayException;
}
