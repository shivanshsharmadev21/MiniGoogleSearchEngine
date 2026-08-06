package com.searchengine;

import com.searchengine.engine.SearchEngine;
import com.searchengine.model.Document;
import com.searchengine.util.Constants;

import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try {

            SearchEngine searchEngine = new SearchEngine();

            searchEngine.indexDocuments(Path.of(Constants.DOCUMENT_FOLDER));

            System.out.println("========================================");
            System.out.println("     Mini Google Search Engine");
            System.out.println("========================================");

            Scanner scanner = new Scanner(System.in);

            while (true) {

                System.out.print("\nSearch (type exit to quit): ");

                String query = scanner.nextLine();

                if (query.equalsIgnoreCase("exit")) {
                    break;
                }

                List<Document> results = searchEngine.search(query);

                if (results.isEmpty()) {

                    System.out.println("\n❌ No matching documents found.");

                } else {

                    System.out.println("\n✅ Results Found:");

                    for (Document document : results) {

                        System.out.println("--------------------------------");
                        System.out.println("File : " + document.getFileName());
                        System.out.println("Words: " + document.getWordCount());
                    }
                }
            }

            scanner.close();

            System.out.println("\nSearch Engine Closed.");

        } catch (Exception e) {

            e.printStackTrace();

        }

    }

}