package com.searchengine.parser;

import com.searchengine.model.Document;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class DocumentParser {

    private final Tokenizer tokenizer = new Tokenizer();

    public Document parse(int id, Path path) throws IOException {

        String content = Files.readString(path);

        List<String> tokens = tokenizer.tokenize(content);

        return new Document(
                id,
                path.getFileName().toString(),
                path,
                content,
                tokens.size()
        );
    }
}