package com.qa.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import static io.restassured.RestAssured.given;

public final class ServerUtil {

    private static final Logger log = LogManager.getLogger(ServerUtil.class);

    private ServerUtil() {
    }

    public static void waitUntilUp(String url) {
        for (int attempt = 1; attempt <= 12; attempt++) {
            try {
                if (given().get(url).statusCode() == 200) {
                    log.info("Server is ready: {}", url);
                    return;
                }
            } catch (Exception e) {
                log.warn("Attempt {}: {}", attempt, e.getMessage());
            }
            pause();
        }
        throw new IllegalStateException("Server did not wake up: " + url);
    }

    private static void pause() {
        try {
            Thread.sleep(10_000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while waiting for the server", e);
        }
    }
}
