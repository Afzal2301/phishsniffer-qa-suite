package com.qa.framework.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.framework.config.ConfigReader;

public abstract class BasePage {

    private static final By SIGN_IN_LINK = By.cssSelector("nav a[href='/login']");
    private static final By SIGN_OUT_BUTTON = By.xpath("//nav//button[normalize-space()='Sign out']");
    private static final By CONFIRM_SIGN_OUT = By.id("confirmOk");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getInt("explicitWaitSeconds")));
    }

    protected WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = waitVisible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected String getText(By locator) {
        return waitVisible(locator).getText().trim();
    }

    protected String waitForText(By locator) {
        wait.until(d -> !d.findElement(locator).getText().trim().isEmpty());
        return driver.findElement(locator).getText().trim();
    }

    protected boolean isPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }

    protected boolean isVisibleWithinWait(By locator) {
        try {
            return waitVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isSignedIn() {
        return isVisibleWithinWait(SIGN_OUT_BUTTON);
    }

    public boolean isSignedOut() {
        return isVisibleWithinWait(SIGN_IN_LINK);
    }

    public void signOut() {
        click(SIGN_OUT_BUTTON);
        click(CONFIRM_SIGN_OUT);
    }

    public String currentPath() {
        return java.net.URI.create(driver.getCurrentUrl()).getPath();
    }
}
