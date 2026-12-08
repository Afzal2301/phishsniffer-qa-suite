package com.phishsniffer.qa.utils;

import java.nio.file.Paths;

/** Test data helpers. Every run uses fresh usernames so tests never clash with old accounts. */
public final class TestData {

    public static final String PASSWORD = "Test@12345";

    private TestData() {
    }

    public static String uniqueUsername() {
        return "qa_" + Long.toString(System.currentTimeMillis(), 36)
                + Integer.toString((int) (Math.random() * 1295), 36);
    }

    public static String emailFor(String username) {
        return username + "@example.com";
    }

    /** Absolute path of a file inside src/test/resources/testdata. */
    public static String resourcePath(String fileName) {
        return Paths.get("src", "test", "resources", "testdata", fileName)
                .toAbsolutePath().toString();
    }
}
