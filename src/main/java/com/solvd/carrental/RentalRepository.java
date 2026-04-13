package com.solvd.carrental;

import java.util.ArrayList;
import java.util.List;

public class RentalRepository<T> {

    private static final org.apache.logging.log4j.Logger logger = org.apache.logging.log4j.LogManager.getLogger(RentalRepository.class);

    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
        logger.info("Added: " + item);
    }

    public T get(int index) {
        return items.get(index);
    }

    public int size() {
        return items.size();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public List<T> getAll() {
        return items;
    }
}