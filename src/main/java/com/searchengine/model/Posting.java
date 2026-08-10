package com.searchengine.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Posting {

    private final int documentId;
    private int frequency;
    private final List<Integer> positions;

    public Posting(int documentId) {
        this.documentId = documentId;
        this.frequency = 0;
        this.positions = new ArrayList<>();
    }

    public void addPosition(int position) {
        positions.add(position);
        frequency++;
    }

    public int getDocumentId() {
        return documentId;
    }

    public int getFrequency() {
        return frequency;
    }

    public List<Integer> getPositions() {
        return Collections.unmodifiableList(positions);
    }

    @Override
    public String toString() {
        return "Posting{" +
                "documentId=" + documentId +
                ", frequency=" + frequency +
                ", positions=" + positions +
                '}';
    }
}