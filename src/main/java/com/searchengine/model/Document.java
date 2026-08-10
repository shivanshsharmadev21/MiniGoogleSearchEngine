package com.searchengine.model;

import java.nio.file.Path;
import java.time.LocalDateTime;

public class Document {

    private final int id;
    private final String fileName;
    private final Path filePath;
    private final String content;
    private final int wordCount;
    private final long fileSize;
    private final LocalDateTime lastModified;

    public Document(
            int id,
            String fileName,
            Path filePath,
            String content,
            int wordCount) {

        this.id = id;
        this.fileName = fileName;
        this.filePath = filePath;
        this.content = content;
        this.wordCount = wordCount;

        long size = 0;
        LocalDateTime modified = null;

        try {
            if (filePath != null) {
                size = java.nio.file.Files.size(filePath);

                modified = LocalDateTime.ofInstant(
                        java.nio.file.Files.getLastModifiedTime(filePath).toInstant(),
                        java.time.ZoneId.systemDefault()
                );
            }
        } catch (Exception ignored) {
        }

        this.fileSize = size;
        this.lastModified = modified;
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

    public long getFileSize() {
        return fileSize;
    }

    public LocalDateTime getLastModified() {
        return lastModified;
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", fileName='" + fileName + '\'' +
                ", wordCount=" + wordCount +
                ", fileSize=" + fileSize +
                ", lastModified=" + lastModified +
                '}';
    }
}