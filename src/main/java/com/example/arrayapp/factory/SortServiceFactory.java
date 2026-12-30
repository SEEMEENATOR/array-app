package com.example.arrayapp.factory;

import com.example.arrayapp.service.SortService;

public interface SortServiceFactory {

    SortService createSortService(SortType sortType);
}
