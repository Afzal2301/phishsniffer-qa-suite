package com.phishsniffer.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME = By.id("loginUser");
    private static final By PASSWORD = By.id("loginPass");
    private static final By SIGN_IN_BUTTON = By.id("loginBtn");
    private static final By ERROR = By.id("loginError");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/login");
        visible(USERNAME);
        return this;
    }

    public LoginPage enterCredentials(String username, String password) {
        if (!username.isEmpty()) {
            type(USERNAME, username);
        }
        if (!password.isEmpty()) {
            type(PASSWORD, password);
        }
        return this;
    }

    public void clickSignIn() {
        click(SIGN_IN_BUTTON);
    }

    /** Successful login: lands on the dashboard. */
    public DashboardPage loginAs(String username, String password) {
        enterCredentials(username, password);
        clickSignIn();
        return new DashboardPage(driver);
    }

    /** Failed login: stays on this page and shows a message. */
    public String errorMessage() {
        return waitForText(ERROR);
    }
}
