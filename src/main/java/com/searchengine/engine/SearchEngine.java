package com.searchengine.engine;

import com.searchengine.cache.SearchCache;
import com.searchengine.history.SearchHistory;
import com.searchengine.index.InvertedIndex;
import com.searchengine.model.Document;
import com.searchengine.model.Posting;
import com.searchengine.model.SearchResult;
import com.searchengine.parser.DocumentParser;
import com.searchengine.parser.Tokenizer;
import com.searchengine.ranking.RankingEngine;
import com.searchengine.spell.SpellChecker;
import com.searchengine.statistics.Statistics;
import com.searchengine.suggestion.SuggestionEngine;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    private final List<Document> documents = new ArrayList<>();
    private final InvertedIndex invertedIndex = new InvertedIndex();
    private final DocumentParser parser = new DocumentParser();
    private final Tokenizer tokenizer = new Tokenizer();
    private final RankingEngine rankingEngine = new RankingEngine();
    private final SuggestionEngine suggestionEngine = new SuggestionEngine();
    private final SearchCache searchCache = new SearchCache();
    private final SearchHistory searchHistory = new SearchHistory();
    private final SpellChecker spellChecker = new SpellChecker();
    private final Statistics statistics = new Statistics();

    public void indexDocuments(Path folderPath) throws IOException {

        documents.clear();
        invertedIndex.clear();
        searchCache.clear();
        searchHistory.clear();
        suggestionEngine.clear();
        spellChecker.clear();
        statistics.reset();

        int documentId = 1;

        try (var stream =
                     Files.newDirectoryStream(folderPath, "*.txt")) {

            for (Path path : stream) {

                Document document =
                        parser.parse(documentId, path);

                documents.add(document);

                List<String> words =
                        tokenizer.tokenize(document.getContent());

                for (int position = 0;
                     position < words.size();
                     position++) {

                    String word = words.get(position);

                    invertedIndex.addWord(
                            word,
                            documentId,
                            position
                    );

                    suggestionEngine.addWord(word);
                    spellChecker.addWord(word);
                }

                documentId++;
            }
        }
    }

    public List<SearchResult> search(String query) {

        long startTime = System.nanoTime();

        if (query == null || query.isBlank()) {
            return new ArrayList<>();
        }

        String normalizedQuery =
                query.trim().toLowerCase();

        searchHistory.add(normalizedQuery);

        if (searchCache.contains(normalizedQuery)) {

            statistics.recordCacheHit();

            List<SearchResult> cachedResults =
                    searchCache.get(normalizedQuery);

            statistics.recordSearch(
                    System.nanoTime() - startTime
            );

            return cachedResults;
        }

        List<String> tokens =
                tokenizer.tokenize(normalizedQuery);

        if (tokens.isEmpty()) {

            statistics.recordSearch(
                    System.nanoTime() - startTime
            );

            return new ArrayList<>();
        }

        String word = tokens.get(0);

        List<Posting> postings =
                invertedIndex.search(word);

        List<SearchResult> results =
                rankingEngine.rank(
                        postings,
                        documents,
                        documents.size(),
                        word
                );

        searchCache.put(
                normalizedQuery,
                results
        );

        statistics.recordSearch(
                System.nanoTime() - startTime
        );

        return results;
    }

    public List<String> getSuggestions(String prefix) {
        return suggestionEngine.suggest(prefix);
    }

    public String checkSpelling(String query) {
        return spellChecker.suggest(query);
    }

    public List<String> getSearchHistory() {
        return searchHistory.getHistory();
    }

    public void clearSearchHistory() {
        searchHistory.clear();
    }

    public Statistics getStatistics() {
        return statistics;
    }

    public int getCacheSize() {
        return searchCache.size();
    }

    public int getDocumentCount() {
        return documents.size();
    }

    public int getIndexedWordCount() {
        return invertedIndex.size();
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public InvertedIndex getInvertedIndex() {
        return invertedIndex;
    }
}