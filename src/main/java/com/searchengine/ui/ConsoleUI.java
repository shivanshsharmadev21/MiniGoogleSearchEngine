package com.searchengine.ui;
import com.searchengine.engine.SearchEngine;

import com.searchengine.model.SearchResult;
import com.searchengine.statistics.Statistics;
import com.searchengine.util.Constants;

import java.util.List;
import java.util.Scanner;
public class ConsoleUI {

    private final SearchEngine searchEngine;
    private final Scanner scanner;

    public ConsoleUI(SearchEngine searchEngine) {
        this.searchEngine = searchEngine;
        this.scanner = new Scanner(System.in);
    }

    public void start() {

        System.out.println("==========================================");
        System.out.println("       " + Constants.APPLICATION_NAME);
        System.out.println("==========================================");

        System.out.println(
                "Commands: /history  /stats  /clear  /exit"
        );

        while (true) {

            System.out.print("\nSearch: ");

            String query =
                    scanner.nextLine().trim();

            if (query.equalsIgnoreCase("/exit")) {
                break;
            }

            if (query.equalsIgnoreCase("/history")) {
                showHistory();
                continue;
            }

            if (query.equalsIgnoreCase("/stats")) {
                showStatistics();
                continue;
            }

            if (query.equalsIgnoreCase("/clear")) {
                searchEngine.clearSearchHistory();
                System.out.println("Search history cleared.");
                continue;
            }

            if (query.isBlank()) {
                System.out.println(
                        "Please enter a search query."
                );
                continue;
            }

            showSuggestions(query);
            showSpellCorrection(query);

            List<SearchResult> results =
                    searchEngine.search(query);

            showResults(results);
        }

        scanner.close();

        System.out.println(
                "\nSearch Engine Closed."
        );
    }

    private void showSuggestions(String query) {

        List<String> suggestions =
                searchEngine.getSuggestions(query);

        if (suggestions.isEmpty()) {
            return;
        }

        System.out.println("\nSuggestions:");

        int limit =
                Math.min(
                        suggestions.size(),
                        Constants.MAX_SUGGESTIONS
                );

        for (int i = 0; i < limit; i++) {

            System.out.println(
                    "  - " + suggestions.get(i)
            );
        }
    }

    private void showSpellCorrection(String query) {

        if (query.contains(" ")) {
            return;
        }

        String suggestion =
                searchEngine.checkSpelling(query);

        if (suggestion != null &&
                !suggestion.equalsIgnoreCase(query)) {

            System.out.println(
                    "Did you mean: " +
                            suggestion +
                            "?"
            );
        }
    }

    private void showResults(
            List<SearchResult> results) {

        System.out.println(
                "\n=========================================="
        );

        System.out.println("SEARCH RESULTS");

        System.out.println(
                "=========================================="
        );

        if (results.isEmpty()) {

            System.out.println(
                    "No matching documents found."
            );

            return;
        }

        int rank = 1;

        for (SearchResult result : results) {

            System.out.println(
                    "\n" +
                            rank +
                            ". " +
                            result
                                    .getDocument()
                                    .getFileName()
            );

            System.out.printf(
                    "   Score       : %.6f%n",
                    result.getScore()
            );

            System.out.println(
                    "   Occurrences : " +
                            result.getOccurrences()
            );

            System.out.println(
                    "   Word Count  : " +
                            result
                                    .getDocument()
                                    .getWordCount()
            );

            System.out.println(
                    "   File Size   : " +
                            result
                                    .getDocument()
                                    .getFileSize() +
                            " bytes"
            );

            System.out.println(
                    "   Modified    : " +
                            result
                                    .getDocument()
                                    .getLastModified()
            );

            System.out.println(
                    "   Snippet     : " +
                            result.getSnippet()
            );

            rank++;
        }

        System.out.println(
                "\nCache entries: " +
                        searchEngine.getCacheSize()
        );
    }

    private void showHistory() {

        List<String> history =
                searchEngine.getSearchHistory();

        System.out.println("\nSearch History:");

        if (history.isEmpty()) {

            System.out.println(
                    "No searches yet."
            );

            return;
        }

        for (int i = history.size() - 1;
             i >= 0;
             i--) {

            System.out.println(
                    "  " + history.get(i)
            );
        }
    }

    private void showStatistics() {

        Statistics statistics =
                searchEngine.getStatistics();

        System.out.println(
                "\n=========================================="
        );

        System.out.println(
                "SEARCH STATISTICS"
        );

        System.out.println(
                "=========================================="
        );

        System.out.println(
                "Documents      : " +
                        searchEngine.getDocumentCount()
        );

        System.out.println(
                "Unique Words   : " +
                        searchEngine.getIndexedWordCount()
        );

        System.out.println(
                "Total Searches : " +
                        statistics.getTotalSearches()
        );

        System.out.println(
                "Cache Hits     : " +
                        statistics.getCacheHits()
        );

        System.out.printf(
                "Cache Hit Rate : %.2f%%%n",
                statistics.getCacheHitRate()
        );

        System.out.printf(
                "Average Search : %.4f ms%n",
                statistics.getAverageSearchTimeMillis()
        );
    }
}