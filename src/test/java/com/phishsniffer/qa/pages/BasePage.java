package com.phishsniffer.qa.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Shared helpers for every page. Elements are always looked up fresh from a By locator,
 * because this app redraws the whole page with JavaScript and old element references go stale.
 */
public abstract class BasePage {

    private static final By SIGN_IN_LINK = By.cssSelector("nav a[href='/login']");
    private static final By SIGN_OUT_BUTTON = By.xpath("//nav//button[normalize-space()='Sign out']");
    private static final By CONFIRM_SIGN_OUT = By.id("confirmOk");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void type(By locator, String text) {
        WebElement field = visible(locator);
        field.clear();
        field.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    /** Waits until an error/message box that is always on the page has some text in it. */
    protected String waitForText(By locator) {
        wait.until(d -> !d.findElement(locator).getText().trim().isEmpty());
        return driver.findElement(locator).getText().trim();
    }

    public boolean isSignedIn() {
        try {
            return visible(SIGN_OUT_BUTTON).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isSignedOut() {
        try {
            return visible(SIGN_IN_LINK).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** Sign out asks "Are you sure?" first, so the confirm button must be clicked too. */
    public void signOut() {
        click(SIGN_OUT_BUTTON);
        click(CONFIRM_SIGN_OUT);
    }

    public String currentPath() {
        return java.net.URI.create(driver.getCurrentUrl()).getPath();
    }
}
