package com.searchengine.model;

import java.nio.file.Path;

public class Document {

    private final int id;
    private final String fileName;
    private final Path filePath;
    private final String content;
    private final int wordCount;

    public Document(int id,
                    String fileName,
                    Path filePath,
                    String content,
                    int wordCount) {

        this.id = id;
        this.fileName = fileName;
        this.filePath = filePath;
        this.content = content;
        this.wordCount = wordCount;
    }

    public int getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public Path getFilePath() {
        return filePath;
    }

    public String getContent() {
        return content;
    }

    public int getWordCount() {
        return wordCount;
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", fileName='" + fileName + '\'' +
                ", wordCount=" + wordCount +
                '}';
    }
}