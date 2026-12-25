package com.qa.framework.utils;

import java.nio.file.Paths;
import java.util.UUID;

public final class TestData {

    public static final String PASSWORD = "Test@12345";

    private TestData() {
    }

    public static String uniqueUsername() {
        return "qa_" + UUID.randomUUID().toString().substring(0, 10);
    }

    public static String emailFor(String username) {
        return username + "@example.com";
    }

    public static String resourcePath(String fileName) {
        return Paths.get("src", "test", "resources", "testdata", fileName).toAbsolutePath().toString();
    }
}
