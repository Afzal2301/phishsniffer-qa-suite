package com.phishsniffer.qa.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.phishsniffer.qa.base.BaseTest;
import com.phishsniffer.qa.pages.DashboardPage;
import com.phishsniffer.qa.pages.LoginPage;
import com.phishsniffer.qa.utils.ApiClient;
import com.phishsniffer.qa.utils.TestData;

public class LoginTest extends BaseTest {

    private String username;

    /** One account is created through the API and shared by the tests in this class. */
    @BeforeClass(alwaysRun = true)
    public void createTestUser() throws Exception {
        username = TestData.uniqueUsername();
        int status = ApiClient.registerUser(
                BASE_URL, username, TestData.emailFor(username), TestData.PASSWORD);
        Assert.assertEquals(status, 201, "Could not create the test account through the API");
    }

    @Test(description = "TC-03: login with correct details opens the dashboard")
    public void validCredentialsOpenDashboard() {
        DashboardPage dashboard = new LoginPage(driver)
                .open(BASE_URL)
                .loginAs(username, TestData.PASSWORD);

        Assert.assertEquals(dashboard.currentPath(), "/dashboard");
        Assert.assertTrue(dashboard.isSignedIn(), "Sign out button should be visible after login");
    }

    @Test(description = "TC-04: login with a wrong password shows an error and stays on the login page")
    public void wrongPasswordShowsError() {
        LoginPage login = new LoginPage(driver).open(BASE_URL);
        login.enterCredentials(username, "WrongPassword1");
        login.clickSignIn();

        Assert.assertEquals(login.errorMessage(), "Incorrect password");
        Assert.assertEquals(login.currentPath(), "/login");
    }

    @Test(description = "TC-04b: login with an unknown username shows an error")
    public void unknownUsernameShowsError() {
        LoginPage login = new LoginPage(driver).open(BASE_URL);
        login.enterCredentials("nobody_" + TestData.uniqueUsername(), TestData.PASSWORD);
        login.clickSignIn();

        Assert.assertEquals(login.errorMessage(), "Username not found");
        Assert.assertEquals(login.currentPath(), "/login");
    }

    @Test(description = "TC-05: login with empty fields shows a validation message")
    public void emptyFieldsShowValidationMessage() {
        LoginPage login = new LoginPage(driver).open(BASE_URL);
        login.clickSignIn();

        Assert.assertEquals(login.errorMessage(), "Enter your username");
        Assert.assertEquals(login.currentPath(), "/login");
    }

    @Test(description = "TC-09: signing out (and confirming) returns to the logged-out state")
    public void signOutReturnsToLoggedOutState() {
        DashboardPage dashboard = new LoginPage(driver)
                .open(BASE_URL)
                .loginAs(username, TestData.PASSWORD);

        dashboard.signOut();

        Assert.assertTrue(dashboard.isSignedOut(), "Sign in link should be visible after sign out");
        Assert.assertEquals(dashboard.currentPath(), "/");
    }
}
