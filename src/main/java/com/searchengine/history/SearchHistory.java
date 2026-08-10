package com.searchengine.history;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SearchHistory {

    private static final int MAX_HISTORY_SIZE = 20;

    private final List<String> history;

    public SearchHistory() {
        history = new ArrayList<>();
    }

    public void add(String query) {

        if (query == null || query.isBlank()) {
            return;
        }

        String normalizedQuery =
                query.trim().toLowerCase();

        // Remove duplicate if it already exists
        history.remove(normalizedQuery);

        // Add latest search at the end
        history.add(normalizedQuery);

        // Keep only the latest 20 searches
        if (history.size() > MAX_HISTORY_SIZE) {
            history.remove(0);
        }
    }

    public List<String> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public String getLatest() {

        if (history.isEmpty()) {
            return null;
        }

        return history.get(history.size() - 1);
    }

    public int size() {
        return history.size();
    }

    public boolean contains(String query) {

        if (query == null || query.isBlank()) {
            return false;
        }

        return history.contains(
                query.trim().toLowerCase()
        );
    }

    public void clear() {
        history.clear();
    }
}