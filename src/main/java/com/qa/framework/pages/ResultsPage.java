package com.qa.framework.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.framework.config.ConfigReader;

public class ResultsPage extends BasePage {

    private static final By HEADING = By.xpath("//h1[normalize-space()='Threat Report']");
    private static final By RISK_SCORE =
            By.xpath("//div[normalize-space()='Risk Score']/following-sibling::div[1]");
    private static final By VERDICT = By.cssSelector(".card .badge");
    private static final By NARRATIVE =
            By.xpath("//div[normalize-space()='Analyst Narrative']/following-sibling::p");

    public ResultsPage(WebDriver driver) {
        super(driver);
        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("scanTimeoutSeconds")))
                .until(ExpectedConditions.visibilityOfElementLocated(HEADING));
    }

    public int riskScore() {
        return Integer.parseInt(getText(RISK_SCORE));
    }

    public String verdict() {
        return getText(VERDICT);
    }

    public String narrative() {
        return getText(NARRATIVE);
    }
}
