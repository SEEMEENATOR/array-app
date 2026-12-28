package com.example.arrayapp.factory;

import com.example.arrayapp.entity.IntArray;

import java.util.List;

public interface IntArrayFactory {

    List<IntArray> createArrays(List<String> lines);
}