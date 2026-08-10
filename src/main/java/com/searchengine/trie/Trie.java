package com.searchengine.trie;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Trie {

    private final TrieNode root;

    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {

        if (word == null || word.isBlank()) {
            return;
        }

        TrieNode current = root;

        for (char ch : word.toLowerCase().toCharArray()) {

            current = current.getChildren()
                    .computeIfAbsent(ch, c -> new TrieNode());
        }

        current.setEndOfWord(true);
    }

    public boolean contains(String word) {

        if (word == null || word.isBlank()) {
            return false;
        }

        TrieNode current = root;

        for (char ch : word.toLowerCase().toCharArray()) {

            current = current.getChildren().get(ch);

            if (current == null) {
                return false;
            }
        }

        return current.isEndOfWord();
    }

    public List<String> autoComplete(String prefix) {

        List<String> suggestions = new ArrayList<>();

        if (prefix == null || prefix.isBlank()) {
            return suggestions;
        }

        String normalizedPrefix = prefix.toLowerCase();

        TrieNode current = root;

        for (char ch : normalizedPrefix.toCharArray()) {

            current = current.getChildren().get(ch);

            if (current == null) {
                return suggestions;
            }
        }

        collectWords(
                current,
                normalizedPrefix,
                suggestions
        );

        return suggestions;
    }

    private void collectWords(
            TrieNode node,
            String word,
            List<String> suggestions) {

        if (node.isEndOfWord()) {
            suggestions.add(word);
        }

        for (Map.Entry<Character, TrieNode> entry
                : node.getChildren().entrySet()) {

            collectWords(
                    entry.getValue(),
                    word + entry.getKey(),
                    suggestions
            );
        }
    }

    public void clear() {
        root.getChildren().clear();
        root.setEndOfWord(false);
    }
}