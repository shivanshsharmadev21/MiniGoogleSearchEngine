

package com.searchengine.cache;

import com.searchengine.model.SearchResult;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class SearchCache {

    private static final int MAX_SIZE = 50;

    private final Map<String, List<SearchResult>> cache;

    public SearchCache() {

        cache = new LinkedHashMap<>(
                16,
                0.75f,
                true
        ) {
            @Override
            protected boolean removeEldestEntry(
                    Map.Entry<String, List<SearchResult>> eldest) {

                return size() > MAX_SIZE;
            }
        };
    }

    public boolean contains(String query) {

        if (query == null || query.isBlank()) {
            return false;
        }

        return cache.containsKey(
                query.trim().toLowerCase()
        );
    }

    public List<SearchResult> get(String query) {

        if (query == null || query.isBlank()) {
            return null;
        }

        return cache.get(
                query.trim().toLowerCase()
        );
    }

    public void put(
            String query,
            List<SearchResult> results) {

        if (query == null ||
                query.isBlank() ||
                results == null) {
            return;
        }

        cache.put(
                query.trim().toLowerCase(),
                results
        );
    }

    public int size() {
        return cache.size();
    }

    public void clear() {
        cache.clear();
    }
}