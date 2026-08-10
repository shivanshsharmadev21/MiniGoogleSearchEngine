package com.searchengine.parser;

import com.searchengine.model.Document;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class DocumentParser {

    public Document parse(int id, Path filePath) throws IOException {

        String content = Files.readString(
                filePath,
                StandardCharsets.UTF_8
        );

        String fileName = filePath.getFileName().toString();

        int wordCount = countWords(content);

        return new Document(
                id,
                fileName,
                filePath,
                content,
                wordCount
        );
    }

    private int countWords(String content) {

        if (content == null || content.isBlank()) {
            return 0;
        }

        return content.trim()
                .split("\\s+")
                .length;
    }
}