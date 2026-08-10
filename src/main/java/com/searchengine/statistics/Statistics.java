package com.searchengine.statistics;

import com.searchengine.model.Document;

import java.util.List;

public class Statistics {

    private long totalSearches;
    private long cacheHits;
    private long totalSearchTimeNanos;

    public Statistics() {
        totalSearches = 0;
        cacheHits = 0;
        totalSearchTimeNanos = 0;
    }

    public void recordSearch(long searchTimeNanos) {
        totalSearches++;
        totalSearchTimeNanos += searchTimeNanos;
    }

    public void recordCacheHit() {
        cacheHits++;
    }

    public long getTotalSearches() {
        return totalSearches;
    }

    public long getCacheHits() {
        return cacheHits;
    }

    public long getTotalSearchTimeNanos() {
        return totalSearchTimeNanos;
    }

    public double getAverageSearchTimeMillis() {

        if (totalSearches == 0) {
            return 0.0;
        }

        return (totalSearchTimeNanos / (double) totalSearches)
                / 1_000_000.0;
    }

    public double getCacheHitRate() {

        if (totalSearches == 0) {
            return 0.0;
        }

        return (double) cacheHits / totalSearches * 100.0;
    }

    public int getTotalDocuments(List<Document> documents) {

        if (documents == null) {
            return 0;
        }

        return documents.size();
    }

    public int getTotalWords(List<Document> documents) {

        if (documents == null) {
            return 0;
        }

        int totalWords = 0;

        for (Document document : documents) {
            totalWords += document.getWordCount();
        }

        return totalWords;
    }

    public void reset() {
        totalSearches = 0;
        cacheHits = 0;
        totalSearchTimeNanos = 0;
    }

    public void printStatistics(List<Document> documents) {

        System.out.println("\n========================================");
        System.out.println("          SEARCH STATISTICS");
        System.out.println("========================================");

        System.out.println(
                "Documents Indexed : "
                        + getTotalDocuments(documents)
        );

        System.out.println(
                "Total Words       : "
                        + getTotalWords(documents)
        );

        System.out.println(
                "Total Searches    : "
                        + totalSearches
        );

        System.out.println(
                "Cache Hits        : "
                        + cacheHits
        );

        System.out.printf(
                "Cache Hit Rate    : %.2f%%%n",
                getCacheHitRate()
        );

        System.out.printf(
                "Average Search    : %.4f ms%n",
                getAverageSearchTimeMillis()
        );

        System.out.println("========================================");
    }
}