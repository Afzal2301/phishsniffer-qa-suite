package com.phishsniffer.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private static final By USERNAME = By.id("regUser");
    private static final By EMAIL = By.id("regEmail");
    private static final By PASSWORD = By.id("regPass");
    private static final By CREATE_BUTTON = By.id("regBtn");
    private static final By FORM_ERROR = By.id("registerError");
    private static final By EMAIL_ERROR = By.id("emailError");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open(String baseUrl) {
        driver.get(baseUrl + "/register");
        visible(USERNAME);
        return this;
    }

    public RegisterPage fillForm(String username, String email, String password) {
        type(USERNAME, username);
        type(EMAIL, email);
        type(PASSWORD, password);
        return this;
    }

    public void clickCreateAccount() {
        click(CREATE_BUTTON);
    }

    /** Successful registration logs the user in and opens the dashboard. */
    public DashboardPage registerAs(String username, String email, String password) {
        fillForm(username, email, password);
        clickCreateAccount();
        return new DashboardPage(driver);
    }

    public String formError() {
        return waitForText(FORM_ERROR);
    }

    public String emailError() {
        return waitForText(EMAIL_ERROR);
    }
}
