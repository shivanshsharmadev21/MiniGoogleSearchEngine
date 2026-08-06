package com.searchengine.engine;

import com.searchengine.index.InvertedIndex;
import com.searchengine.model.Document;
import com.searchengine.parser.DocumentParser;
import com.searchengine.parser.Tokenizer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class SearchEngine {

    private final List<Document> documents;
    private final InvertedIndex invertedIndex;
    private final DocumentParser parser;
    private final Tokenizer tokenizer;

    public SearchEngine() {
        documents = new ArrayList<>();
        invertedIndex = new InvertedIndex();
        parser = new DocumentParser();
        tokenizer = new Tokenizer();
    }

    public void indexDocuments(Path folderPath) throws IOException {

        int documentId = 1;

        for (Path path : Files.newDirectoryStream(folderPath, "*.txt")) {

            Document document = parser.parse(documentId, path);

            documents.add(document);

            List<String> words = tokenizer.tokenize(document.getContent());

            for (int i = 0; i < words.size(); i++) {
                invertedIndex.addWord(words.get(i), documentId, i);
            }

            documentId++;
        }
    }

    public List<Document> search(String word) {

        List<Document> results = new ArrayList<>();

        var postings = invertedIndex.search(word);

        for (var posting : postings) {

            for (Document document : documents) {

                if (document.getId() == posting.getDocumentId()) {
                    results.add(document);
                }
            }
        }

        return results;
    }

    public void printIndex() {
        invertedIndex.printIndex();
    }
}