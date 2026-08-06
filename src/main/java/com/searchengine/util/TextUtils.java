package com.searchengine.util;

public class TextUtils {

    private TextUtils() {}

    public static String normalize(String text) {

        return text
                .toLowerCase()
                .replaceAll("[^a-zA-Z ]", " ")
                .trim();
    }

}