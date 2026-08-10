package com.searchengine.parser;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class StopWords {

    private final Set<String> stopWords;

    public StopWords() {
        stopWords = new HashSet<>(Arrays.asList(
                "a", "an", "the",
                "and", "or", "but",
                "if", "then", "else",
                "is", "am", "are", "was", "were",
                "be", "been", "being",
                "to", "of", "in", "on", "at",
                "for", "from", "with", "by",
                "as", "into", "about",
                "this", "that", "these", "those",
                "it", "its",
                "i", "you", "he", "she", "we", "they",
                "my", "your", "his", "her", "our", "their"
        ));
    }

    public boolean isStopWord(String word) {

        if (word == null || word.isBlank()) {
            return false;
        }

        return stopWords.contains(word.toLowerCase());
    }

    public Set<String> getStopWords() {
        return new HashSet<>(stopWords);
    }
}