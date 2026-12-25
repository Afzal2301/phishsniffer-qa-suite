package com.qa.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    private static final By START_INVESTIGATING =
            By.xpath("//button[normalize-space()='Start Investigating']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open(String baseUrl) {
        driver.get(baseUrl);
        waitVisible(START_INVESTIGATING);
        return this;
    }

    public ScanPage startInvestigating() {
        click(START_INVESTIGATING);
        wait.until(ExpectedConditions.urlContains("/scan"));
        return new ScanPage(driver);
    }
}
