package com.searchengine.parser;

import java.util.HashSet;
import java.util.Set;

public class StopWords {

    private static final Set<String> STOP_WORDS = new HashSet<>();

    static {

        String[] words = {
                "a","an","the","is","am","are","was","were",
                "to","of","for","and","or","in","on","at",
                "with","by","from","as","be","been","being"
        };

        for (String word : words) {
            STOP_WORDS.add(word);
        }
    }

    public static boolean isStopWord(String word) {
        return STOP_WORDS.contains(word);
    }

}