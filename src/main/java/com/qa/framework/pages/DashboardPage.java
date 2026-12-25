package com.qa.framework.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DashboardPage extends BasePage {

    private static final By HEADING = By.xpath("//h1[normalize-space()='Overview']");

    public DashboardPage(WebDriver driver) {
        super(driver);
        wait.until(ExpectedConditions.urlContains("/dashboard"));
        waitVisible(HEADING);
    }
}
