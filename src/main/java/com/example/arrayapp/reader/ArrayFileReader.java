package com.example.arrayapp.reader;

import com.example.arrayapp.exception.ArrayException;
import java.util.List;

public interface ArrayFileReader {

    List<String> readArrayLines(String filePath) throws ArrayException;
}