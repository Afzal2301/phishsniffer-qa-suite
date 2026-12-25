package com.qa.framework.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

public final class ScreenshotUtil {

    private static final Logger log = LogManager.getLogger(ScreenshotUtil.class);
    private static final String FOLDER = "screenshots";

    private ScreenshotUtil() {
    }

    public record Screenshot(String path, String base64) {
    }

    public static Screenshot capture(WebDriver driver, String testName) {
        if (driver == null) {
            return null;
        }
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
            Path target = Path.of(FOLDER, testName + "_" + time + "_t" + Thread.currentThread().getId() + ".png");
            Files.createDirectories(target.getParent());
            Files.write(target, bytes);
            return new Screenshot(target.toAbsolutePath().toString(), Base64.getEncoder().encodeToString(bytes));
        } catch (Exception e) {
            log.error("Could not take screenshot for {}", testName, e);
            return null;
        }
    }
}
