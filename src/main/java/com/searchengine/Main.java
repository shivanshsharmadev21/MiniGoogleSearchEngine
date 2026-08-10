package com.searchengine;

import com.searchengine.engine.SearchEngine;
import com.searchengine.ui.ConsoleUI;
import com.searchengine.util.Constants;

import java.nio.file.Path;

public class Main {

    public static void main(String[] args) {

        try {

            SearchEngine searchEngine =
                    new SearchEngine();

            System.out.println(
                    "Indexing documents..."
            );

            searchEngine.indexDocuments(
                    Path.of(
                            Constants.DOCUMENT_FOLDER
                    )
            );

            System.out.println(
                    "Documents indexed: " +
                            searchEngine.getDocumentCount()
            );

            ConsoleUI consoleUI =
                    new ConsoleUI(searchEngine);

            consoleUI.start();

        } catch (Exception e) {

            System.err.println(
                    "Failed to start search engine."
            );

            e.printStackTrace();
        }
    }
}