package com.searchengine.util;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FileLoader {

    public List<Path> loadDocuments(Path folderPath)
            throws IOException {

        List<Path> files = new ArrayList<>();

        if (folderPath == null || !Files.exists(folderPath)) {
            return files;
        }

        if (!Files.isDirectory(folderPath)) {
            return files;
        }

        try (DirectoryStream<Path> stream =
                     Files.newDirectoryStream(folderPath, "*.txt")) {

            for (Path path : stream) {

                if (Files.isRegularFile(path)) {
                    files.add(path);
                }
            }
        }

        return files;
    }

    public int countDocuments(Path folderPath)
            throws IOException {

        return loadDocuments(folderPath).size();
    }
}