package com.phishsniffer.qa.base;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import static io.restassured.RestAssured.given;

public class BaseTest {

    private static final Logger log = LogManager.getLogger(BaseTest.class);

    protected static final String BASE_URL =
            System.getProperty("baseUrl", "https://phishsniffer.onrender.com");

    protected WebDriver driver;

    @BeforeSuite(alwaysRun = true)
    public void wakeUpServer() throws InterruptedException {
        for (int attempt = 1; attempt <= 12; attempt++) {
            try {
                if (given().get(BASE_URL).statusCode() == 200) {
                    log.info("Server is up");
                    return;
                }
            } catch (Exception e) {
                log.warn("Server not ready: {}", e.getMessage());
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
        log.info("Starting Chrome");
        driver = new ChromeDriver(options);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        if (driver != null) {
            log.info("Closing Chrome");
            driver.quit();
            driver = null;
        }
    }

    public WebDriver getDriver() {
        return driver;
    }
}
