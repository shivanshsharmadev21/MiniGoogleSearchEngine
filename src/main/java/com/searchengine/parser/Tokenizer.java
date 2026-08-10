package com.searchengine.parser;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    private final StopWords stopWords;

    public Tokenizer() {
        stopWords = new StopWords();
    }

    public List<String> tokenize(String text) {

        List<String> tokens = new ArrayList<>();

        if (text == null || text.isBlank()) {
            return tokens;
        }

        String cleanedText = text
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ");

        String[] words = cleanedText.trim().split("\\s+");

        for (String word : words) {

            if (!word.isBlank() && !stopWords.isStopWord(word)) {
                tokens.add(word);
            }
        }

        return tokens;
    }
}