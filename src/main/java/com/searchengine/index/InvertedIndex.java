package com.searchengine.index;

import com.searchengine.model.Posting;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InvertedIndex {

    // Word -> List of Postings
    private final Map<String, List<Posting>> index;

    public InvertedIndex() {
        index = new HashMap<>();
    }

    // Add a word to the index
    public void addWord(String word, int documentId, int position) {

        word = word.toLowerCase();

        List<Posting> postingList = index.get(word);

        // If the word is not present, create a new posting list
        if (postingList == null) {

            postingList = new ArrayList<>();

            Posting posting = new Posting(documentId);
            posting.addPosition(position);

            postingList.add(posting);

            index.put(word, postingList);

            return;
        }

        // Check if this document already exists in the posting list
        for (Posting posting : postingList) {

            if (posting.getDocumentId() == documentId) {

                posting.addPosition(position);

                return;
            }
        }

        // Word found in a new document
        Posting posting = new Posting(documentId);
        posting.addPosition(position);

        postingList.add(posting);
    }

    // Search a word
    public List<Posting> search(String word) {

        return index.getOrDefault(word.toLowerCase(), new ArrayList<>());
    }

    // Print the whole index
    public void printIndex() {

        for (Map.Entry<String, List<Posting>> entry : index.entrySet()) {

            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    // Return the complete index
    public Map<String, List<Posting>> getIndex() {
        return index;
    }

    // Total unique words indexed
    public int size() {
        return index.size();
    }

    // Check if a word exists
    public boolean containsWord(String word) {
        return index.containsKey(word.toLowerCase());
    }

    // Clear the index
    public void clear() {
        index.clear();
    }
}