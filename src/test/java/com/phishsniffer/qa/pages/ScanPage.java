package com.phishsniffer.qa.pages;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ScanPage extends BasePage {

    private static final By FILE_INPUT = By.id("emlFileInput");
    private static final By SELECTED_FILE_NAME = By.id("emlFileName");
    private static final By ANALYSE_BUTTON =
            By.xpath("//button[contains(normalize-space(),'Analyse Now')]");
    private static final By ERROR_TOAST = By.cssSelector(".toast.error");

    public ScanPage(WebDriver driver) {
        super(driver);
    }

    public ScanPage open(String baseUrl) {
        driver.get(baseUrl + "/scan");
        visible(ANALYSE_BUTTON);
        return this;
    }

    /**
     * The real file input is hidden (display:none) and the page opens it by clicking the drop zone.
     * Selenium cannot type into a hidden input, so we make it visible first, then send the file path.
     */
    public ScanPage chooseFile(String absolutePath) {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(FILE_INPUT));
        ((JavascriptExecutor) driver).executeScript("arguments[0].style.display='block';", input);
        input.sendKeys(absolutePath);
        wait.until(ExpectedConditions.textToBe(SELECTED_FILE_NAME, new File(absolutePath).getName()));
        return this;
    }

    public void clickAnalyse() {
        click(ANALYSE_BUTTON);
    }

    /** Scans call several threat intel APIs, so the report can take a while to open. */
    public ResultsPage analyseAndOpenResults() {
        clickAnalyse();
        new WebDriverWait(driver, Duration.ofSeconds(120))
                .until(ExpectedConditions.urlContains("/results/"));
        return new ResultsPage(driver);
    }

    /** Text of the red error pop-up that appears when a scan fails. */
    public String errorToastText() {
        return new WebDriverWait(driver, Duration.ofSeconds(120))
                .until(ExpectedConditions.visibilityOfElementLocated(ERROR_TOAST))
                .getText().trim();
    }
}
