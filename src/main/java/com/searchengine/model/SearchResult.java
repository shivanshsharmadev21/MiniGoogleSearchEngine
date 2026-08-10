package com.searchengine.model;

public class SearchResult {

    private final Document document;
    private final double score;
    private final int occurrences;
    private final String snippet;

    public SearchResult(
            Document document,
            double score,
            int occurrences,
            String snippet) {

        this.document = document;
        this.score = score;
        this.occurrences = occurrences;
        this.snippet = snippet;
    }

    public Document getDocument() {
        return document;
    }

    public double getScore() {
        return score;
    }

    public int getOccurrences() {
        return occurrences;
    }

    public String getSnippet() {
        return snippet;
    }

    @Override
    public String toString() {
        return "SearchResult{" +
                "file='" + document.getFileName() + '\'' +
                ", score=" + score +
                ", occurrences=" + occurrences +
                ", snippet='" + snippet + '\'' +
                '}';
    }
}