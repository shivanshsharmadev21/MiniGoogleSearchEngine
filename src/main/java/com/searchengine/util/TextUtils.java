package com.searchengine.util;

public final class TextUtils {

    private TextUtils() {
    }

    public static String normalize(String text) {

        if (text == null || text.isBlank()) {
            return "";
        }

        return text
                .toLowerCase()
                .replaceAll("[^a-z0-9\\s]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    public static String[] words(String text) {

        String normalized = normalize(text);

        if (normalized.isEmpty()) {
            return new String[0];
        }

        return normalized.split("\\s+");
    }

    public static int wordCount(String text) {

        return words(text).length;
    }

    public static boolean containsIgnoreCase(
            String text,
            String query) {

        if (text == null || query == null) {
            return false;
        }

        return text.toLowerCase()
                .contains(query.toLowerCase());
    }

    public static String createSnippet(
            String text,
            String query,
            int maxLength) {

        if (text == null || text.isBlank()) {
            return "";
        }

        if (maxLength <= 0) {
            return "";
        }

        String lowerText = text.toLowerCase();
        String lowerQuery =
                query == null ? "" : query.toLowerCase();

        int index = lowerText.indexOf(lowerQuery);

        if (index == -1) {
            return text.length() > maxLength
                    ? text.substring(0, maxLength) + "..."
                    : text;
        }

        int start = Math.max(0, index - 40);

        int end = Math.min(
                text.length(),
                start + maxLength
        );

        String snippet = text.substring(start, end);

        if (start > 0) {
            snippet = "..." + snippet;
        }

        if (end < text.length()) {
            snippet += "...";
        }

        return snippet;
    }
}