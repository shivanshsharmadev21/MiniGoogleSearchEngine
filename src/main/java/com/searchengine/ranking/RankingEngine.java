package com.searchengine.ranking;

import com.searchengine.model.Document;
import com.searchengine.model.Posting;
import com.searchengine.model.SearchResult;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankingEngine {

    private final TFIDFCalculator calculator;

    public RankingEngine() {
        calculator = new TFIDFCalculator();
    }

    public List<SearchResult> rank(
            List<Posting> postings,
            List<Document> documents,
            int totalDocuments,
            String query) {

        List<SearchResult> results = new ArrayList<>();

        if (postings == null ||
                postings.isEmpty() ||
                documents == null ||
                documents.isEmpty() ||
                totalDocuments <= 0) {

            return results;
        }

        int documentsContainingWord = postings.size();

        for (Posting posting : postings) {

            for (Document document : documents) {

                if (document.getId()
                        == posting.getDocumentId()) {

                    double score =
                            calculator.calculateScore(
                                    posting.getFrequency(),
                                    document.getWordCount(),
                                    totalDocuments,
                                    documentsContainingWord
                            );

                    String snippet =
                            createSnippet(
                                    document.getContent(),
                                    query
                            );

                    SearchResult result =
                            new SearchResult(
                                    document,
                                    score,
                                    posting.getFrequency(),
                                    snippet
                            );

                    results.add(result);

                    break;
                }
            }
        }

        results.sort(
                Comparator.comparingDouble(
                        SearchResult::getScore
                ).reversed()
        );

        return results;
    }

    private String createSnippet(
            String content,
            String query) {

        if (content == null ||
                content.isBlank()) {

            return "";
        }

        if (query == null ||
                query.isBlank()) {

            return content.length() > 120
                    ? content.substring(0, 120) + "..."
                    : content;
        }

        String lowerContent =
                content.toLowerCase();

        String lowerQuery =
                query.toLowerCase();

        int index =
                lowerContent.indexOf(lowerQuery);

        if (index == -1) {

            return content.length() > 120
                    ? content.substring(0, 120) + "..."
                    : content;
        }

        int start =
                Math.max(0, index - 40);

        int end =
                Math.min(
                        content.length(),
                        index + query.length() + 80
                );

        String snippet =
                content.substring(start, end);

        if (start > 0) {
            snippet = "..." + snippet;
        }

        if (end < content.length()) {
            snippet += "...";
        }

        return snippet;
    }
}