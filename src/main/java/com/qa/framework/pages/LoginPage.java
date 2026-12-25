package com.qa.framework.pages;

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
        waitVisible(USERNAME);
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

    public DashboardPage loginAs(String username, String password) {
        enterCredentials(username, password);
        clickSignIn();
        return new DashboardPage(driver);
    }

    public String errorMessage() {
        return waitForText(ERROR);
    }
}
