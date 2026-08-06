package com.searchengine.util;

import java.io.IOException;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class FileLoader {

    public List<Path> loadDocuments(Path folderPath) throws IOException {

        List<Path> files = new ArrayList<>();

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(folderPath, "*.txt")) {

            for (Path file : stream) {
                files.add(file);
            }

        }

        return files;
    }
}