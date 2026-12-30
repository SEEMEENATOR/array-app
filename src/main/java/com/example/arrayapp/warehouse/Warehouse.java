package com.example.arrayapp.warehouse;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class Warehouse {

    private static final Warehouse INSTANCE = new Warehouse();

    private final Map<String, ArrayStatistics> statisticsMap = new HashMap<>();

    private Warehouse() {
    }

    public static Warehouse getInstance() {
        return INSTANCE;
    }

    public void put(String id, ArrayStatistics statistics) {
        statisticsMap.put(id, statistics);
    }

    public Optional<ArrayStatistics> getStatistics(String id) {
        return Optional.ofNullable(statisticsMap.get(id));
    }

    public boolean remove(String id) {
        return statisticsMap.remove(id) != null;
    }

    public Map<String, ArrayStatistics> getAllStatistics() {
        return new HashMap<>(statisticsMap);
    }
}