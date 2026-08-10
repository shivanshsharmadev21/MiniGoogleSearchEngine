package com.searchengine.suggestion;

import com.searchengine.trie.Trie;

import java.util.List;

public class SuggestionEngine {

    private final Trie trie;

    public SuggestionEngine() {
        trie = new Trie();
    }

    public void addWord(String word) {

        if (word == null || word.isBlank()) {
            return;
        }

        trie.insert(word);
    }

    public void addWords(List<String> words) {

        if (words == null) {
            return;
        }

        for (String word : words) {
            addWord(word);
        }
    }

    public List<String> suggest(String prefix) {

        if (prefix == null || prefix.isBlank()) {
            return List.of();
        }

        return trie.autoComplete(
                prefix.trim().toLowerCase()
        );
    }

    public boolean contains(String word) {

        if (word == null || word.isBlank()) {
            return false;
        }

        return trie.contains(
                word.trim().toLowerCase()
        );
    }

    public void clear() {
        trie.clear();
    }
}