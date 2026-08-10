package com.searchengine.ranking;

public class TFIDFCalculator {

    public double calculateTF(int frequency, int totalWords) {

        if (totalWords <= 0) {
            return 0.0;
        }

        return (double) frequency / totalWords;
    }

    public double calculateIDF(
            int totalDocuments,
            int documentsContainingWord) {

        if (totalDocuments <= 0 || documentsContainingWord <= 0) {
            return 0.0;
        }

        return Math.log(
                (double) totalDocuments / documentsContainingWord
        );
    }

    public double calculateScore(
            int frequency,
            int totalWords,
            int totalDocuments,
            int documentsContainingWord) {

        double tf = calculateTF(
                frequency,
                totalWords
        );

        double idf = calculateIDF(
                totalDocuments,
                documentsContainingWord
        );

        return tf * idf;
    }
}