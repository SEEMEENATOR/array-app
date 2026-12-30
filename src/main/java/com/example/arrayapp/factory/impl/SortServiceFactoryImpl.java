package com.example.arrayapp.factory.impl;

import com.example.arrayapp.factory.SortServiceFactory;
import com.example.arrayapp.factory.SortType;
import com.example.arrayapp.service.BubbleSortService;
import com.example.arrayapp.service.SelectionSortService;
import com.example.arrayapp.service.SortService;

public class SortServiceFactoryImpl implements SortServiceFactory {

    @Override
    public SortService createSortService(SortType sortType) {
        return switch (sortType) {
            case BUBBLE -> new BubbleSortService();
            case SELECTION -> new SelectionSortService();
        };
    }
}
