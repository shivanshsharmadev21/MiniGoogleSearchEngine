package com.searchengine.parser;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    public List<String> tokenize(String text) {

        List<String> tokens = new ArrayList<>();

        text = text.toLowerCase();

        text = text.replaceAll("[^a-zA-Z ]", " ");

        String[] words = text.split("\\s+");

        for (String word : words) {

            if (word.isBlank())
                continue;

            if (StopWords.isStopWord(word))
                continue;

            tokens.add(word);
        }

        return tokens;
    }
}