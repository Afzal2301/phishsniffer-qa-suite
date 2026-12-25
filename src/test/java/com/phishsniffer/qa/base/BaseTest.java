package com.phishsniffer.qa.base;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import static io.restassured.RestAssured.given;

public class BaseTest {

    protected static final String BASE_URL =
            System.getProperty("baseUrl", "https://phishsniffer.onrender.com");

    protected WebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void wakeUpServer() throws InterruptedException {
        for (int attempt = 1; attempt <= 12; attempt++) {
            try {
                if (given().get(BASE_URL).statusCode() == 200) {
                    return;
                }
            } catch (Exception e) {
                System.out.println("Server not ready: " + e.getMessage());
            }
            Thread.sleep(10_000);
        }
        throw new IllegalStateException("Server did not wake up");
    }

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        if (Boolean.getBoolean("headless")) {
            options.addArguments("--headless=new", "--window-size=1366,900",
                    "--no-sandbox", "--disable-dev-shm-usage");
        } else {
            options.addArguments("--start-maximized");
        }
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser(ITestResult result) {
        if (driver == null) {
            return;
        }
        if (result.getStatus() == ITestResult.FAILURE) {
            saveScreenshot(result.getName());
        }
        driver.quit();
    }

    private void saveScreenshot(String testName) {
        try {
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path target = Paths.get("target", "screenshots", testName + ".png");
            Files.createDirectories(target.getParent());
            Files.copy(source.toPath(), target, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            System.out.println("Could not save screenshot: " + e.getMessage());
        }
    }
}
