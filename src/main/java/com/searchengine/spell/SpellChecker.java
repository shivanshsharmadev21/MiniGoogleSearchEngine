package com.searchengine.spell;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpellChecker {

    private final Map<String, Integer> wordFrequency;

    public SpellChecker() {
        wordFrequency = new HashMap<>();
    }

    public void addWord(String word) {

        if (word == null || word.isBlank()) {
            return;
        }

        String normalizedWord =
                word.toLowerCase().trim();

        wordFrequency.merge(
                normalizedWord,
                1,
                Integer::sum
        );
    }

    public void addWords(List<String> words) {

        if (words == null) {
            return;
        }

        for (String word : words) {
            addWord(word);
        }
    }

    public String suggest(String word) {

        if (word == null || word.isBlank()) {
            return null;
        }

        String query =
                word.toLowerCase().trim();

        if (wordFrequency.containsKey(query)) {
            return query;
        }

        String bestMatch = null;

        int bestDistance =
                Integer.MAX_VALUE;

        int bestFrequency = -1;

        for (Map.Entry<String, Integer> entry
                : wordFrequency.entrySet()) {

            String candidate =
                    entry.getKey();

            if (Math.abs(
                    candidate.length()
                            - query.length()
            ) > 3) {
                continue;
            }

            int distance =
                    levenshteinDistance(
                            query,
                            candidate
                    );

            if (distance < bestDistance ||
                    (distance == bestDistance &&
                            entry.getValue()
                                    > bestFrequency)) {

                bestDistance = distance;
                bestMatch = candidate;
                bestFrequency = entry.getValue();
            }
        }

        if (bestDistance <= 2) {
            return bestMatch;
        }

        return null;
    }

    public int getVocabularySize() {
        return wordFrequency.size();
    }

    public void clear() {
        wordFrequency.clear();
    }

    private int levenshteinDistance(
            String first,
            String second) {

        int[][] dp =
                new int[
                        first.length() + 1
                        ][
                        second.length() + 1
                        ];

        for (int i = 0;
             i <= first.length();
             i++) {

            dp[i][0] = i;
        }

        for (int j = 0;
             j <= second.length();
             j++) {

            dp[0][j] = j;
        }

        for (int i = 1;
             i <= first.length();
             i++) {

            for (int j = 1;
                 j <= second.length();
                 j++) {

                int cost =
                        first.charAt(i - 1)
                                == second.charAt(j - 1)
                                ? 0
                                : 1;

                dp[i][j] =
                        Math.min(
                                Math.min(
                                        dp[i - 1][j] + 1,
                                        dp[i][j - 1] + 1
                                ),
                                dp[i - 1][j - 1]
                                        + cost
                        );
            }
        }

        return dp[
                first.length()
                ][
                second.length()
                ];
    }
}